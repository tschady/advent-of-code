(ns aoc.2026.d01
  (:require
   [aoc.file-util :as f]))

(def input (f/read-ints "2026/d01.txt"))

(defn solve [input sort-fn]
  (->> input
       frequencies
       (sort-by val sort-fn)
       (take 3)
       (map first)
       (reduce *)))

(defn part-1 [input] (solve input >))

(defn part-2 [input] (solve input <))
