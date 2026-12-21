class Solution {
    public int xorAllNums(int[] nums1, int[] nums2) {
        int xorNums1=0;
        int xorNums2=0;
        int xorResult=0;

        for(int i=0;i<nums1.length;i++){
            xorNums1=xorNums1^nums1[i];
        }

        for(int i=0;i<nums2.length;i++){
            xorNums2=xorNums2^nums2[i];
        }

        if(nums1.length % 2 ==1){
            xorResult^=xorNums2;
        }

        if(nums2.length % 2 == 1){
            xorResult ^= xorNums1;
        }

        return xorResult;
    }
}
