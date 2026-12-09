class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> mp = new HashMap<>();
        int len = nums.length;
        for(int i=0;i<len;i++){
            if(mp.get(target-nums[i])!= null){
                return new int[]{i,mp.get(target-nums[i])};
            }else{
                mp.put(nums[i],i);
            }
        }
        return new int[]{0,0};
    }
}