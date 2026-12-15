class Solution {
    public int findDuplicate(int[] nums) {
        //hashmap&hashset not opti tc-O(n) sc-O(n)
        //int fast&slow pointer sc-O(1)
        int slow=0;
        int fast=0;
        do{
            slow=nums[slow];
            fast=nums[nums[fast]];
            if(slow==fast){
                break;
            }
        }while(slow!=fast);

        slow=0;
        while(slow!=fast){
            slow=nums[slow];
            fast=nums[fast];
        }
        return slow;
    }
}