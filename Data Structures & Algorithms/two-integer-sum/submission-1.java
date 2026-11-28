class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] intPair = new int[2];
        Map<Integer, Integer> passThrough = new HashMap<>();
        for (int i = 0 ; i < nums.length ; i++) {
            if(passThrough.containsKey(target - nums[i])) {
                intPair[1] = i ;
                intPair[0] = passThrough.get(target-nums[i]);
            }
            passThrough.put(nums[i], i);
        }

        return intPair;
    }
}
