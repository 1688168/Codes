from collections import defaultdict
from typing import List


class Solution:
    def wordSquares(self, words: List[str]) -> List[List[str]]:
        n = len(words[0])
        results = []
        by_prefix = defaultdict(list)

        # Map each prefix to the words that start with it.
        for word in words:
            for length in range(n):
                prefix = word[:length]
                by_prefix[prefix].append(word)

        def backtrack(square: List[str]) -> None:
            row = len(square)

            if row == n:
                # Copy the list because backtracking will modify it.
                results.append(square.copy())
                return

            # Earlier rows determine the prefix required for this row.
            prefix = "".join(square[i][row] for i in range(row))

            for word in by_prefix.get(prefix, []):
                square.append(word)       # Choose
                backtrack(square)         # Explore
                square.pop()              # Undo

        backtrack([])
        return results