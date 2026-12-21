class Solution {
    public int largestCombination(int[] candidates) {
        int max=Integer.MIN_VALUE;

        for(int i=0;i<32;i++){

            int count=0;

            for(int j=0;j<candidates.length;j++){
                if((candidates[j] & (1<<i)) !=0 ){
                    count++;
                }
                
            }

            if(count>max){
                max=count;
            }
        }

        return max;



    }

    private int getBitCount(int n){
        int count=0;

        while(n>0){
            n= n & (n-1);
            count++;
        }

        return count;
    }
}
