class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();

        for(String str : strs) {
            map.computeIfAbsent(findFreq(str), k -> new ArrayList<>()).add(str);
        }

        for(String key : map.keySet()) {
            res.add(map.get(key));
        }

        return res;
    }

    String findFreq(String str) {
        int freq[] = new int[26];

        for(char ch : str.toCharArray()) {
            freq[ch - 'a']++;
        }

        return Arrays.toString(freq);
    }
}
