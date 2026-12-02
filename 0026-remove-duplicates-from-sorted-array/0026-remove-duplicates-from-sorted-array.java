class Solution {
    public int removeDuplicates(int[] nums) {
        int left=0;
        
        int right=1;
        int count=0;
        while(right<nums.length){
            if(nums[left]!=nums[right]){
             left++;
             count++;
             nums[left]=nums[right];
        }
        
            right++;
        
        
    }
      return left + 1;
      
}
}