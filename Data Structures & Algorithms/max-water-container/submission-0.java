class Solution {
    public int maxArea(int[] heights) {
        int areaMax = 0 ;
        int i = 0 ;
        int j = heights.length - 1;

        while (i < j) {
            int area = (j - i) * Math.min(heights[i],heights[j]);
            areaMax = Math.max(areaMax, area);
            if(heights[i] < heights[j]) {
                i++;
            } else {
                j--;
            }
        }

        return areaMax;
    }
}
