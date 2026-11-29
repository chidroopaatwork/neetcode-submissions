class Solution {
    public int longestConsecutive(int[] nums) {
        // Handle empty array edge case
        if (nums == null || nums.length == 0) {
            return 0;
        }

        //can only consider the number as a beginning of the sequence if that number - 1 doesnt exist
        //convert array into set for easier lookups
        Set<Integer> numsSet = new HashSet<>();

        for (int i : nums) {
            numsSet.add(i);
        }

        int longestPossibleSequence = 0;

        for (int i : nums) {
            if(!numsSet.contains(i-1)){
               int tempLongestSequence = 1;
               int lookUpInt = i;
               while (numsSet.contains(lookUpInt+1)){
                tempLongestSequence +=1 ;
                lookUpInt +=1;
            }
            longestPossibleSequence = Math.max(longestPossibleSequence, tempLongestSequence);
            }
        }
    

        return longestPossibleSequence;
    }
}
