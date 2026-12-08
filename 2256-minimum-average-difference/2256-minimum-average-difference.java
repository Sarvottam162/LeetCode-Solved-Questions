class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long[] prefixSum = new long[n];
        long[] ans = new long[n];


        prefixSum[0] = nums[0];
        
        for(int i = 1; i<n; i++){
            prefixSum[i] = (prefixSum[i-1] + nums[i]);
        }
        int div = 1;
        for(int i = 0 ;i<n; i++){
            prefixSum[i]  = prefixSum[i]/div;
            div++;
        }

        long suffixSum[] = new long[n];
        suffixSum[n-1] = 0;

        for(int i = n - 2; i>=0; i--){
            suffixSum[i] = suffixSum[i+1] + nums[i+1];
        } 
        div = n - 1;
        for(int i = 0 ; i<n; i++){
            if(div != 0 ) suffixSum[i] = suffixSum[i] / div;
            div--;
        }
        long min = Integer.MAX_VALUE;
        for(int i = 0 ;i < n; i++){
            ans[i] = Math.abs(suffixSum[i]  -  prefixSum[i]);
            min = Math.min(min,ans[i]);
        }

        for(int i = 0 ; i<n; i++){
            if(min == ans[i])return i;
        }
        return 0;
    }
}