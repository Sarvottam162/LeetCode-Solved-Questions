class Solution {
    public long subArrayRanges(int[] nums) {
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        long sum = 0;
        int n = nums.length;

        for(int i = 0 ; i < n; i++){
            largest = nums[i];
            smallest = nums[i];
            for(int j = i; j<n; j++){
                largest = Math.max(largest,nums[j]);
                smallest = Math.min(smallest,nums[j]);
                sum += (largest - smallest);
            }
        }
        return sum;
    }
}