class Solution {
    public int removeDuplicates(int[] nums) {
        int a=0,i=0;
        while(i<=nums.length-1){
            
            if(nums[a]!=nums[i]){
                a++;
                nums[a]=nums[i];
            }
            i++;
        }
        return a+1;
    }
}