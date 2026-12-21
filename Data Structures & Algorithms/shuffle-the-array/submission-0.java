class Solution {
    public int[] shuffle(int[] nums, int n) {
        int result[]= new int[2*n];

        int evenIndex=0;
        int oddIndex=nums.length/2;
        int index=0;

        for(int i=0;i<n;i++){           
            result[index++]=nums[evenIndex++];             
            result[index++]=nums[oddIndex++];
        }

        return result;
    }
}
