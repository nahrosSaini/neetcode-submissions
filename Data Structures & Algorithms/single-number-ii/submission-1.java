class Solution {
    public int singleNumber(int[] nums) {
        int result=0;

        for(int i=0;i<32;i++){
            int countOfSetBits=0;

            for(int j=0;j<nums.length;j++){
                if((nums[j] & (1<<i) ) !=0 ){
                    countOfSetBits++;
                }
            }

            if((countOfSetBits % 3) !=0 ){
                result= result + (1<<i);
            }
        }

        return result;
    }
}
