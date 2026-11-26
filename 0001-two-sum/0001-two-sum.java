class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;

       HashMap<Integer,Integer> map = new HashMap<>();

       for(int i=0;i<n;i++){
            int sum = target- nums[i];

            if(map.containsKey(sum)){
                return new int[] {map.get(sum),i};
            }
            map.put(nums[i],i);
       }

       return new int[] {};
    }
}