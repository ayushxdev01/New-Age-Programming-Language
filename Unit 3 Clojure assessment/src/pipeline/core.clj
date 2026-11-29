(ns pipeline.core
  (:require [clojure.java.jdbc :as jdbc]
            [ring.adapter.jetty :as jetty]
            [ring.util.response :as resp])
  (:gen-class))

(def db-spec
  {:classname   "org.h2.Driver"
   :subprotocol "h2:file"
   :subname     "./data/pipeline_db"})

(def sample-orders
  [{:id 1 :customer "Ayush" :category "cloud"  :amount 1200.0 :active true}
   {:id 2 :customer "Riya"  :category "ai"     :amount 2450.5 :active true}
   {:id 3 :customer "Kabir" :category "cloud"  :amount 800.0  :active false}
   {:id 4 :customer "Neha"  :category "ai"     :amount 1750.0 :active true}
   {:id 5 :customer "Dev"   :category "devops" :amount 950.0  :active true}])

(defn init-db! []
  (try
    (jdbc/db-do-commands
     db-spec
     "CREATE TABLE IF NOT EXISTS processed_orders (
        id INT PRIMARY KEY,
        customer VARCHAR(100),
        category VARCHAR(50),
        net_amount DOUBLE
      )")
    (println "Database table initialized successfully")
    (catch Exception e
      (println "DB init error:" (.getMessage e)))))

(defn write-order! [row]
  (try
    (jdbc/execute!
     db-spec
     ["MERGE INTO processed_orders (id, customer, category, net_amount) KEY(id) VALUES (?, ?, ?, ?)"
      (:id row) (:customer row) (:category row) (:net_amount row)])
    {:ok true :id (:id row)}
    (catch Exception e
      (println "DB write error for id" (:id row) "->" (.getMessage e))
      {:ok false :error (.getMessage e)})))

(defn read-orders []
  (try
    (jdbc/query db-spec ["SELECT id, customer, category, net_amount FROM processed_orders ORDER BY id"])
    (catch Exception e
      (println "DB read error ->" (.getMessage e))
      [])))

(defn process-dataset [records]
  ;; Transducer pipeline + sequence functions (filter, map, reduce) + Java interop
  (let [xform (comp
               (filter :active)
               (map (fn [item]
                      (let [discounted (* (:amount item) 0.9)
                            ;; Java interop: Math/round and String/format
                            rounded-amt (/ (Math/round (* discounted 100.0)) 100.0)]
                        {:id (:id item)
                         :customer (:customer item)
                         :category (:category item)
                         :net_amount rounded-amt
                         :label (String/format "%s [%s]: Rs.%.2f"
                                               (to-array [(:customer item)
                                                          (.toUpperCase ^String (:category item))
                                                          (double rounded-amt)]))}))))
        transformed (into [] xform records)
        high-value (filter #(>= (:net_amount %) 1000.0) transformed)
        total-net (reduce (fn [acc row] (+ acc (:net_amount row))) 0.0 transformed)]
    {:processed transformed
     :high-value-count (count high-value)
     :total-net total-net}))

(defn app-handler [request]
  (case (:uri request)
    "/" (-> (resp/response "Clojure Data Pipeline running. Try /summary or /health")
            (resp/content-type "text/plain"))
    "/health" (-> (resp/response "{:status \"ok\"}")
                  (resp/content-type "application/edn"))
    "/summary" (let [db-rows (read-orders)
                     total (reduce + 0.0 (map :net_amount db-rows))]
                 (-> (resp/response (pr-str {:count (count db-rows)
                                             :total-net total
                                             :records db-rows}))
                     (resp/content-type "application/edn")))
    (-> (resp/response "{:error \"not found\"}")
        (resp/status 404)
        (resp/content-type "application/edn"))))

(defn -main [& _]
  (println "=== Starting Clojure Data Pipeline ===")
  (init-db!)
  (let [{:keys [processed high-value-count total-net]} (process-dataset sample-orders)]
    (doseq [row processed]
      (println (:label row))
      (write-order! row))
    (println "High-value count (>= 1000):" high-value-count)
    (println "Total net amount (reduce):" total-net)
    (println "Starting Ring HTTP server on http://localhost:3000 ...")
    (jetty/run-jetty app-handler {:port 3000 :join? false})
    (println "Server is up at http://localhost:3000/summary")))