class Solution {
    public int sumofdigits(int n){
        int sum=0;
        while(n>0){
            int d=n%10;
            sum=sum+(d*d);
            n=n/10;
        }
        return sum;
    }

    public boolean isHappy(int n) {
        //19->82->68->100->1
        int slow=n;
        int fast=n;
        while(fast!=1){
            slow=sumofdigits(slow);
            fast=sumofdigits(sumofdigits(fast));

            if(fast==1){
                return true;
            }
            if(fast==slow){
                return false;
            }
        }
        return true;

    }
}