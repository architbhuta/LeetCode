class Solution {
    public int missingNumber(int[] nums) {
        int sum=0;
        for (int n: nums){
            sum=sum+n;
        }
        int realsum= (nums.length*(nums.length +1))/2;
        return realsum - sum;
    }
}