class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> duplicates = new HashSet<>();
        for (int i : nums) {
            if (duplicates.contains(i)) {
                return true;
            } 
            duplicates.add(i);
        }
        return false;
    }
}