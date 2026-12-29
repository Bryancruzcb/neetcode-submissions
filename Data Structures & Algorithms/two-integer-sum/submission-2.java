class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> hm = new HashMap<>();
        int difference;
        for(int i = 0; i < nums.length; i++){
           difference = target - nums[i];
           if(hm.containsKey(difference)){
            return new int[]{hm.get(difference), i};
           }
           hm.put(nums[i],i);
        }
    return new int[0];

    }
}
