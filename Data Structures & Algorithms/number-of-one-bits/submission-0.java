class Solution {
    public int hammingWeight(int n) {
        int noOfSetBits=0;

        while(n>0){
            noOfSetBits++;
            n=n & (n-1);
        }

        return noOfSetBits;
    }
}
