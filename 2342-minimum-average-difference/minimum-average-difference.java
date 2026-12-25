class Solution {
    public int minimumAverageDifference(int[] nums) {
        long tsum=0;
        for(int i=0;i<nums.length;i++){
            tsum+=nums[i];
        }
        long psum=0;
        long ans=0;
        long min=Long.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            int n=nums.length-i-1;
            psum+=nums[i];
            tsum-=nums[i];
            long rightAvg=(n==0)?0:tsum/n;
            long diff=Math.abs((psum/(i + 1))-rightAvg);
            if (diff<min) {
                min=diff;
                ans=i;
            }
        }
        return (int)ans;
    }
}