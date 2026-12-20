class Solution {
    public int[] singleNumber(int[] nums) {
        
        int xor=0;

        for(int i=0;i<nums.length;i++){
            xor^=nums[i];
        }

        int firstSetBit=1;

        while((xor & firstSetBit) ==0){
            firstSetBit<<=1;
        }

        int result[]=new int[2];

        for(int i=0;i<nums.length;i++){
            if( (nums[i] & firstSetBit) != 0){
                result[0]^=nums[i];
            }else{
                result[1]^=nums[i];
            }
        }

        return result;


    }
}