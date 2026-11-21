(ns lab11.exp20
  (:import [java.util ArrayList HashMap]))

(println "=== 1. STATIC JAVA METHODS ===")
(println "Math/abs -42:" (Math/abs -42))
(println "System/currentTimeMillis:" (System/currentTimeMillis))
(println "Math/max 15 28:" (Math/max 15 28))

(println "\n=== 2 & 3. OBJECT INSTANTIATION & INSTANCE METHODS ===")
(let [al (ArrayList.)
      hm (HashMap.)]
  (.add al "Clojure")
  (.add al "Java")
  (.add al "Interop")
  (println "ArrayList after .add:" al)
  (println "ArrayList .size:" (.size al))
  (println "ArrayList element at index 1 (.get):" (.get al 1))

  (.put hm :lang "Clojure")
  (.put hm :runtime "JVM")
  (println "HashMap after .put:" hm)
  (println "HashMap value for :runtime (.get):" (.get hm :runtime))

  (println "\n=== 4. COLLECTION CONVERSION (JAVA <-> CLOJURE) ===")
  (let [clj-vec (vec al)
        clj-map (into {} hm)
        back-to-arraylist (ArrayList. ["A" "B" "C"])]
    (println "ArrayList -> Clojure vector:" clj-vec (type clj-vec))
    (println "HashMap -> Clojure map:" clj-map (type clj-map))
    (println "Clojure vector -> ArrayList:" back-to-arraylist (type back-to-arraylist))))