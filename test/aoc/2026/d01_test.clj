(ns aoc.2026.d01-test
    (:require
     [aoc.2026.d01 :as sut]
     [clojure.test :refer :all]))

(deftest challenges
  (is (= 112105312 (sut/part-1 sut/input)))
  (is (= 142554384 (sut/part-2 sut/input))))
