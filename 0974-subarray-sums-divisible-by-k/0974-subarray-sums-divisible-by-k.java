class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int count =0;
        int prefix=0;

        int[] rem=new int[k];
        rem[0]=1;
        for(int i=0;i<nums.length;i++){
            prefix=prefix+nums[i];
       
            int r = prefix % k;

            if (r < 0) {
                r = r + k;
            }

            count = count + rem[r];

            rem[r]++;
        }

        return count;
    }
}