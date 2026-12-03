(ns aoc.2026.d02-test
    (:require
     [aoc.2026.d02 :as sut]
     [clojure.test :refer :all]))

(deftest challenges
  (is (= 3362 (sut/part-1 sut/input)))
  (is (= 5509 (sut/part-2 sut/input))))
