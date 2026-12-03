(ns aoc.2026.d02
  (:require
   [aoc.file-util :as f]
   [clojure.string :as str :refer [index-of]]))

(def input (f/read-file "2026/d02.txt"))

(def waypts "roygbv")
(def cycle-len (count waypts))

(defn distance [c1 c2]
  (if (= c1 c2)
    cycle-len
    (mod (- (index-of waypts c2) (index-of waypts c1)) cycle-len)))

(defn part-1 [input]
  (:sum (reduce (fn [acc nxt]
                  (-> acc
                      (update :sum + (distance (:cur acc) nxt))
                      (assoc :cur nxt)))
                {:sum 0 :cur \r}
                (seq input))))

(defn part-2 [input]
  (:sum (reduce (fn [acc k]
                  (if-let [v (get (frequencies input) k)]
                    (-> acc
                        (update :sum + (distance (:cur acc) k))
                        (update :sum + (* cycle-len (dec v)))
                        (assoc :cur k))
                    acc))
                {:sum 0 :cur \r}
                (conj (butlast (reverse waypts)) \r))))
