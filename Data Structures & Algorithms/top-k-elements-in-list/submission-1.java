class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //bucket sort approach now
        //get the frequencies
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int i : nums) {
            frequencyMap.put(i, frequencyMap.getOrDefault(i,0)+1);
        }

        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i <= nums.length; i++) {
            buckets.add(new ArrayList<>());
        }

        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            buckets.get(entry.getValue()).add(entry.getKey());
        }

        int[] result = new int[k];
        int index = 0;
        for (int i = buckets.size() - 1; i >= 0 && index < k; i--) {
             for (int n : buckets.get(i)) {
                result[index++] = n;
                if (index == k) break;
            }
        }

        return result;
    }
}