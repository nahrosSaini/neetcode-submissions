class Solution {
    public int[] countBits(int n) {
        int countOfSetBits[]=new int[n+1];

        for(int i=0;i<=n;i++){
            countOfSetBits[i]=getCountOfSetBits(i);
        }
        
        return countOfSetBits;
    }

    private int getCountOfSetBits(int n){
        int totalSetBits=0;

        while(n>0){
            totalSetBits++;
            n= n & (n-1);
        }

        return totalSetBits;
    }
}
