class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        int size = nums.length;
        Set s = new HashSet<>();
        for(int i = 0; i < size;i++){
            s.add(nums[i]);
        }

        return size != s.size();
    }
}