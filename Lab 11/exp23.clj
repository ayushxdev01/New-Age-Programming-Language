(defn withdraw [balance amount]
  (when (neg? amount)
    (throw (ex-info "Withdrawal amount cannot be negative"
                    {:code :invalid-amount
                     :requested amount
                     :balance balance})))
  (when (> amount balance)
    (throw (ex-info "Insufficient balance for withdrawal"
                    {:code :insufficient-funds
                     :requested amount
                     :balance balance
                     :shortfall (- amount balance)})))
  (- balance amount))

(defn run-guarded [label f]
  (println (str "\n--- Case: " label " ---"))
  (try
    (let [result (f)]
      (println "Success result:" result)
      result)
    (catch ArithmeticException e
      (println "Caught ArithmeticException:" (.getMessage e))
      :arithmetic-fallback)
    (catch NullPointerException e
      (println "Caught NullPointerException:" (.getMessage e))
      :null-fallback)
    (catch clojure.lang.ExceptionInfo e
      (let [data (ex-data e)]
        (println "Caught custom ex-info:" (ex-message e))
        (println "Error data (ex-data):" data)
        (if (= :insufficient-funds (:code data))
          (do
            (println "Recovering gracefully using available balance:" (:balance data))
            (:balance data))
          :recovered-default)))
    (finally
      (println "Cleanup block (finally) executed for:" label))))

(println "=== EXCEPTION HANDLING DEMO ===")
(run-guarded "Division by zero" #(/ 100 0))
(run-guarded "Null pointer dereference" #(.toUpperCase nil))
(run-guarded "Custom ex-info (insufficient funds)" #(withdraw 500 800))
(run-guarded "Custom ex-info (negative amount)" #(withdraw 500 -50))
(run-guarded "Valid withdrawal" #(withdraw 500 200))