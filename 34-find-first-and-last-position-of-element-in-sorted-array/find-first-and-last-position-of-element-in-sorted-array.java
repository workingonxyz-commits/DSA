class Solution {
    public int firstocc(int[] nums, int target){
        int s=0;
        int l=nums.length-1;
        int res=-1;
        while(s<=l){
            int m= s+(l-s)/2;
            if(nums[m]==target){
                res=m;
                l=m-1;
            }else if(nums[m]<target){
                s=m+1;
            }else{
                l=m-1;
            }
        }
        return res;
    }
    public int lastocc(int[] nums,int target){
        int s=0;
        int l=nums.length-1;
        int res=-1;
        while(s<=l){
            int m=s+(l-s)/2;
            if(nums[m]==target){
                res=m;
                s=m+1;
            }else if(nums[m]<target){
                s=m+1;
            }else{
                l=m-1;
            }
        }
        return res;
    }
    public int[] searchRange(int[] nums, int target) {
        int a=firstocc(nums,target);
        if(a==-1){
            return new int[]{-1,-1};
        }
        int b=lastocc(nums,target);
        return new int[]{a,b};

    }
}