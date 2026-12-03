class Solution {
    public int reverseBits(int n) {
        for (int i = 0; i < 16 ; i ++) {
            int j = 31 - i;
            int firstBit = ((n >> i) & 1);
            int secondBit = ((n >> j) & 1);

            n = (n & ~(1 << i)) | (secondBit << i);
            n = (n & ~(1 << j)) | (firstBit << j);
        }

        return n;
    }
}
