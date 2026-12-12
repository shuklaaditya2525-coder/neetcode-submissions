class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer>Map=new HashMap<>();
        for(int i = 0 ; i < nums.length;i++){
            int Complements = target - nums[i];
            if(Map.containsKey(Complements)){
                return new int[]{
                    Map.get(Complements),i
                };
            }
            Map.put(nums[i],i);
        }
        return new int[]{};        
    }
}