class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] chArr = s.toCharArray();
            Arrays.sort(chArr);
            String sortedString = Arrays.toString(chArr);
            //String sortedString = new String(chArr);
            if(!map.containsKey(sortedString)) {
                map.put(sortedString, new ArrayList<>());
            }
            map.get(sortedString).add(s);

        }
        List<List<String>> result = new ArrayList<>();
        for(List<String> s : map.values()) {
            result.add(s);
        }
        return result;
    }
}
