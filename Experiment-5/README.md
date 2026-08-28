```markdown
# Experiment 5

## Title

Implementation of Edit Distance Computation and Fuzzy Search using Wagner-Fischer Algorithm.

## Objective

To implement the Wagner-Fischer dynamic programming algorithm for calculating edit distance between two strings and use it for fuzzy searching.

## Algorithm

The Wagner-Fischer algorithm calculates the minimum number of operations required to transform one string into another.

The allowed operations are:

1. Insertion
2. Deletion
3. Replacement

## Formula

If characters are equal:

D[i][j] = D[i-1][j-1]

Otherwise:

D[i][j] = 1 + min(
    D[i-1][j],
    D[i][j-1],
    D[i-1][j-1]
)

## Fuzzy Search

Fuzzy search compares a query string with words in a dictionary using edit distance.

A word is considered a match when:

Edit Distance <= Threshold

## Time Complexity

O(m × n)

where:

m = length of first string

n = length of second string

## Space Complexity

O(m × n)

## Sample Input

First string:
kitten

Second string:
sitting

Search word:
algoritm

Maximum allowed edit distance:
2

## Expected Edit Distance

3

The fuzzy search should identify "algorithm" as a match for the misspelled query "algoritm".
```

