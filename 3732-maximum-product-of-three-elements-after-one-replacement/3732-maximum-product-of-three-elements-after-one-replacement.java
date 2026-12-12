class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
    
        if(n == 3){
            long a = (long) nums[0] * nums[1];
            long b = (long) nums[0] * nums[2];
            long c = (long) nums[1] * nums[2];

            long abc = Math.max(Math.max(Math.abs(a) , Math.abs(b)) , Math.abs(c));
            return abc * 100000L;
        }
        

        long a = (long) nums[0]*nums[1];
        long b = (long) nums[n-1]*nums[n-2];
        long c = (long) nums[n-1]*nums[0];

        long max_of_left_right = Math.max(Math.max(Math.abs(a) , Math.abs(b)) ,Math.abs(c)) * 100000L;

      return  max_of_left_right;
    }
}