class Solution {
    public int missingNumber(int[] nums) {
        Set<Integer> numsSet = new HashSet<>();
        for (int num : nums) {
            numsSet.add(num); 
         }
        for (int i =0 ; i <= nums.length ; i++) {
            if (! numsSet.contains(i)) {
                return i;
            }
        }

        return 0;
    }
}
