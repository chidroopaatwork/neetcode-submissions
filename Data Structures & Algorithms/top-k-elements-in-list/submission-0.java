class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //straight forward approach
        //map the frequencies
        Map<Integer, Integer> freq = new HashMap<>();
        for (int i : nums) {
            freq.put(i, freq.getOrDefault(i,0) + 1);
        }

        //sort the values acc to frequency
        List<Map.Entry<Integer, Integer>> entries = new ArrayList<>   (freq.entrySet());
        entries.sort((a, b) -> b.getValue() - a.getValue());

        //parse the entries for results
        int[] result = new int[k];
        for (int i =0 ; i < k ; i ++) {
            result[i] = entries.get(i).getKey();
        }

        return result;
    }
}
