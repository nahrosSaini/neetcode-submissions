class Solution {
    public int missingNumber(int[] nums) {
        
        // int diff=0;

        // for(int i=0;i<=nums.length;i++){
        //     diff+=i;
        // }

        // for(int i=0;i<nums.length;i++){
        //     diff-=nums[i];
        // }

        // return diff;

        // Lets try to do with XOR for fastest execution.

        // 1. lets do XOR of all numbers from 0 -> n
        int missingNumber=0;
        for(int i=0;i<=nums.length;i++){
            missingNumber^=i;
        }

        // 2. no lets do the XOR with numbers in array.
        // what will happen is same numbers will cancel out and remaining number will be the answer.

        for(int i=0;i<nums.length;i++){
            missingNumber^=nums[i];
        }

        return missingNumber;
    }
    
}
