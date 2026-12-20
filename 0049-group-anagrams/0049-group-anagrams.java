class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mp = new HashMap<>();
        for(int i = 0;i<strs.length;i++){
            String s = strs[i];
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            mp.computeIfAbsent(key, k-> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(mp.values());
    }
}