import java.util.*;

class Solution {
    private int n;
    private List<List<String>> results;
    private Map<String, List<String>> byPrefix;

    public List<List<String>> wordSquares(String[] words) {
        n = words[0].length();
        results = new ArrayList<>();
        byPrefix = new HashMap<>();

        // Map each prefix to the words that start with it.
        for (String word : words) {
            for (int len = 0; len < n; len++) {
                String prefix = word.substring(0, len);
                byPrefix.computeIfAbsent(prefix, key -> new ArrayList<>())
                        .add(word);
            }
        }

        backtrack(new ArrayList<>());
        return results;
    }

    private void backtrack(List<String> square) {
        int row = square.size();

        if (row == n) {
            // Make a copy because square changes during backtracking.
            results.add(new ArrayList<>(square));
            return;
        }

        // Earlier rows determine the prefix required for this row.
        StringBuilder prefix = new StringBuilder();
        for (int i = 0; i < row; i++) {
            prefix.append(square.get(i).charAt(row));
        }

        List<String> candidates = byPrefix.get(prefix.toString());
        if (candidates == null) {
            return;
        }

        for (String word : candidates) {
            square.add(word);                     // Choose
            backtrack(square);                    // Explore
            square.remove(square.size() - 1);     // Undo
        }
    }
}