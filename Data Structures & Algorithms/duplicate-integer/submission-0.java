class Solution {
    public boolean hasDuplicate(int[] nums) {
       
        Set<Integer> seek=new HashSet<>();

        for(int i=0;i<nums.length;i++){

            if(seek.contains(nums[i])){
                return true;
            }else{
                seek.add(nums[i]);
            }

        }

        return false;
    }
}