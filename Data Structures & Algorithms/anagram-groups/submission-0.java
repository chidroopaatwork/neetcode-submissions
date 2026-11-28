class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            int[] frequencies = new int[26];
            for (int i =0 ; i < s.length() ; i ++) {
                frequencies[s.charAt(i) - 'a'] += 1;
            }
            StringBuilder sb = new StringBuilder();
            for(int j=0; j<26; j++) {
                sb.append("#").append(frequencies[j]);
            }
            String tempString = sb.toString();
            if(!map.containsKey(tempString)) {
                map.put(tempString, new ArrayList<String>());
            }
            map.get(tempString).add(s);
        }
        List<List<String>> result = new ArrayList<>();
        for(List<String> s : map.values()) {
            result.add(s);
        }
        return result;
    }
}
