(ns bird-watcher)

(def last-week 
  [0 2 5 3 7 8 4]
  )

(defn today [birds]
  (last birds)
  )

(defn inc-bird [birds]
  (conj (pop birds) (inc (today birds ) ) )
  )

(defn day-without-birds? [birds]
  (boolean (some zero? birds)  )
  )

(defn n-days-count [birds n]
  ( reduce + (conj(take n birds))))

(defn busy-days [birds]
  (count (filter  #(>= % 5) birds))) 

(def pattern [1 0 1 0 1 0 1])

(defn odd-week? [birds]
  (= pattern birds))
