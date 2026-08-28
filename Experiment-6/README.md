
# Experiment 6

## Title

Implementation of Sequence Alignment and Bitmask Dynamic Programming for Optimization Problems.

## Objective

To implement sequence alignment using dynamic programming and solve an optimization problem using bitmask dynamic programming.

## Part 1: Sequence Alignment

Sequence alignment is used to find the best alignment between two sequences by inserting gaps and matching or mismatching characters.

The algorithm uses dynamic programming to find the optimal alignment score.

### Scoring

- Match = +2
- Mismatch = -1
- Gap = -2

### Time Complexity

O(m × n)

where:

m = length of first sequence

n = length of second sequence

### Space Complexity

O(m × n)

## Part 2: Bitmask Dynamic Programming

Bitmask dynamic programming is used to represent the set of visited cities using bits.

For this experiment, the Traveling Salesman Problem (TSP) is solved using bitmask DP.

The objective is to find the minimum-cost route that:

1. Starts from City 1
2. Visits every city exactly once
3. Returns to City 1

### State Representation

dp[mask][city]

where:

mask represents the set of visited cities and city represents the current city.

### Time Complexity

O(n² × 2ⁿ)

### Space Complexity

O(n × 2ⁿ)

## Sample Sequences

Sequence 1:

AGTACGCA

Sequence 2:

TATGC

## TSP Distance Matrix

0  10  15  20

10  0  35  25

15  35  0  30

20  25  30  0

## Expected Minimum TSP Cost

80

## Conclusion

Sequence alignment was implemented using dynamic programming to obtain an optimal alignment between two sequences. Bitmask dynamic programming was implemented to solve the Traveling Salesman optimization problem efficiently by representing visited cities using bitmasks.

