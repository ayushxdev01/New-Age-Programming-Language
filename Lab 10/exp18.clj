
(println "=== COLLECTION 1 ===")

(def numbers [1 2 3 4 5 6 7 8 9 10])

(println "Original Collection:" numbers)

(def squared (map #(* % %) numbers))
(println "Squared using map:" squared)

(def even-numbers (filter even? numbers))
(println "Even Numbers using filter:" even-numbers)

(def total (reduce + numbers))
(println "Sum using reduce:" total)

(println "First 5 Numbers using take:" (take 5 numbers))
(println "After dropping 5 Numbers:" (drop 5 numbers))

(def result1
  (->> numbers
       (filter even?)
       (map #(* % %))
       (take 3)))

(println "Threading Result:" result1)


(println "\n=== COLLECTION 2 ===")

(def numbers2 [11 12 13 14 15 16 17 18 19 20])

(println "Original Collection:" numbers2)

(def squared2 (map #(* % %) numbers2))
(println "Squared using map:" squared2)

(def even-numbers2 (filter even? numbers2))
(println "Even Numbers using filter:" even-numbers2)

(def total2 (reduce + numbers2))
(println "Sum using reduce:" total2)

(println "First 5 Numbers using take:" (take 5 numbers2))
(println "After dropping 5 Numbers:" (drop 5 numbers2))

(def result2
  (->> numbers2
       (filter even?)
       (map #(* % %))
       (take 3)))

(println "Threading Result:" result2)