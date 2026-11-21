(println "=== LIST ===")
(def my-list '(10 20 30 40))
(def new-list (conj my-list 5))

(println "Original List:" my-list)
(println "First Element:" (first my-list))
(println "Rest of List:" (rest my-list))
(println "New List using conj:" new-list)


(println "\n=== VECTOR ===")
(def my-vector [10 20 30 40])
(def new-vector (conj my-vector 50))

(println "Original Vector:" my-vector)
(println "Element at Index 2:" (get my-vector 2))
(println "Count:" (count my-vector))
(println "New Vector using conj:" new-vector)


(println "\n=== MAP ===")
(def my-map {:name "Ayush" :age 21 :course "CSE"})
(def new-map (assoc my-map :age 22))
(def removed-map (dissoc my-map :course))

(println "Original Map:" my-map)
(println "Name:" (get my-map :name))
(println "Updated Map:" new-map)
(println "Map after dissoc:" removed-map)


(println "\n=== SET ===")
(def my-set #{10 20 30})
(def new-set (conj my-set 40))
(def removed-set (disj my-set 20))

(println "Original Set:" my-set)
(println "Contains 20:" (contains? my-set 20))
(println "New Set using conj:" new-set)
(println "Set after disj:" removed-set)
