class Solution {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer,Integer> seek=new HashMap();

        for(int i=0;i<nums.length;i++){
            seek.put(nums[i],i);
        }
        
        for(int i=0;i<nums.length;i++){
            if(seek.containsKey(target-nums[i]) && i != seek.get(target-nums[i]) ){               
                return new int[]{i,seek.get(target-nums[i])};
            }
        }

        return new int[]{};

    }
}
