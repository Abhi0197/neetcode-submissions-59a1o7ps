class Solution {
    public int[] getConcatenation(int[] nums) {

        int size = nums.length*2;
        int[] ans = new int[size];

        for(int i = 0; i < size; i++) {
            if(i < size/2) {
                ans[i] = nums[i];
            } else {
                ans[i] = nums[i-size/2];
            }
        }
        
        return ans;
    }
}