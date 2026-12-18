class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, ArrayList<String>> mapping = new HashMap<>();

        for (String str: strs) {
            String key = str.chars()
                            .sorted()
                            .mapToObj(Character::toString)
                            .collect(Collectors.joining());
            if (!mapping.containsKey(key)) {
                mapping.put(key, new ArrayList<>());
            }
            mapping.get(key).add(str);
        }
        return new ArrayList<>(mapping.values());
    }
}
