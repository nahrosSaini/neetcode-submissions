class Solution {
    public int[] shuffle(int[] nums, int n) {

        // Here is a clever approach of storing numbers
        // the goal would be to store two numbers into one number.

        for(int i=0;i<n;i++){
            nums[i]= nums[i] << 10 | nums[i+n];
        }

        // now since we have both numbers 
         int[] result = new int[2 * n];
        int index=0;
        for(int i=0;i<n;i++){
            int firstNumber=nums[i] >> 10;
            int secondNumber= nums[i] & ((1 << 10 ) -1);
            result[index++]=firstNumber;
            result[index++]=secondNumber;
        }

        return result;


        // int result[]= new int[2*n];

        // int evenIndex=0;
        // int oddIndex=nums.length/2;
        // int index=0;

        // for(int i=0;i<n;i++){           
        //     result[index++]=nums[evenIndex++];             
        //     result[index++]=nums[oddIndex++];
        // }

        // return result;
    }
}
