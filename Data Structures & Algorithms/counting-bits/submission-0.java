class Solution {
    public int[] countBits(int n) {
        int[] result = new int[n+1];
        result[0] = 0;

        for (int i =1 ; i <=n ; i++) {
            boolean checkMask = true;
            int j = 0;
            int bitCount = 0;
            while(checkMask) {
               int bitMask = 1 << j;
               if (bitMask > i) {
                checkMask = false;
               } else {
                 if ((i & bitMask) != 0) {
                    bitCount +=1;   
                 }
                 j +=1;
               }
            }
            result[i] = bitCount;
        }

        return result;
    }
}
