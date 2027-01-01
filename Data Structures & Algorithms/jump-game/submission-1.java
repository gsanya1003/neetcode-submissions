class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length -1;
        int i = n;
        for(int j = n-1; j >=0; j--){
            if(nums[j] + j >= i){
                i = j;
            }
            else
            continue;
        }
        return i==0;

        
    }
}
