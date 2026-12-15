from typing import List


class TrieNode:
    def __init__(self):
        self.children = {}
        self.words = []


class Solution:
    def wordSquares(self, words: List[str]) -> List[List[str]]:
        n = len(words[0])
        root = TrieNode()

        # Build the trie.
        for word in words:
            node = root
            node.words.append(word)  # Empty prefix: all words are candidates.

            for char in word:
                if char not in node.children:
                    node.children[char] = TrieNode()

                node = node.children[char]
                node.words.append(word)

        results = []

        def find_candidates(prefix: str) -> List[str]:
            node = root

            for char in prefix:
                if char not in node.children:
                    return []
                node = node.children[char]

            return node.words

        def backtrack(square: List[str]) -> None:
            row = len(square)

            if row == n:
                results.append(square.copy())
                return

            # Read column `row` from the rows already chosen.
            prefix = "".join(square[i][row] for i in range(row))

            for word in find_candidates(prefix):
                square.append(word)
                backtrack(square)
                square.pop()

        backtrack([])
        return results