class Solution {
    public boolean isValidSudoku(char[][] board) {
        List<Set<Character>> columns = IntStream.range(0, 9)
            .mapToObj(i -> new HashSet<Character>())
            .collect(Collectors.toList());

        List<Set<Character>> fields = IntStream.range(0, 9)
            .mapToObj(i -> new HashSet<Character>())
            .collect(Collectors.toList());

        for (int j = 0; j < 9; j++) {
            Set<Character> row = new HashSet<>();
            for (int i = 0; i < 9; i++) {
                char sign = board[j][i];
                int fieldIndex = getFieldIndex(j, i);

                if (sign == '.') continue;
                if (row.contains(sign)) return false;
                if (columns.get(i).contains(sign)) return false;
                if (fields.get(fieldIndex).contains(sign)) return false;

                row.add(sign);
                columns.get(i).add(sign);
                fields.get(fieldIndex).add(sign);
            }
        }

        return true;
    }

    private int getFieldIndex(int j, int i) {
        int fieldJ = j / 3, fieldI = i / 3;
        return 3 * fieldJ + fieldI;
    }
}
