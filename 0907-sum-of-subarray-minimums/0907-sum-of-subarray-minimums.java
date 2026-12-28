class Solution {
    public int sumSubarrayMins(int[] arr) {
        long mod = 1000000007;
        int n = arr.length;
        int[] PSE = new int[n]; //Previous Smaller Element -> stores indexes
        int[] NSE = new int[n]; //Next Smaller Element -> stores indexes

        Stack<Integer> st = new Stack<>();

        // calculating PSE

        for(int i = 0; i < n; i++){

            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }

            if(st.isEmpty()){
                PSE[i] = -1;
            }else{
                PSE[i] = st.peek();
            }
            st.push(i);
        }
        // calculating NSE
        st = new Stack<>();

        for(int i = n-1; i >= 0; i--){

            while(!st.isEmpty() && arr[st.peek()] > arr[i]){
                st.pop();
            }

            if(st.isEmpty()){
                NSE[i] = n;
            }else{
                NSE[i] = st.peek();
            }
            st.push(i);
        }
        long ans = 0;
        for(int i = 0 ; i < n; i++){
            long L = i - PSE[i];
            long R = NSE[i] - i;

            long C = (long)arr[i] * L * R; //each element Contribution
            ans = (ans +  C) % mod;
        }
        return (int) ans;
    }
}