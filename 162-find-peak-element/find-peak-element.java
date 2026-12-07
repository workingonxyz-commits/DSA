class Solution {
    public int findPeakElement(int[] nums) {
        int s=0;
        int l=nums.length-1;
        while(s<l){
            int m=s+(l-s)/2;
            if(nums[m]<nums[m+1]){
                s=m+1;
            }
            else if(nums[m]>nums[m+1]){
                l=m;
            }
        }
        return s;
    }
}