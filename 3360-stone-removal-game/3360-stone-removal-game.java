class Solution {
    public boolean canAliceWin(int n) {
        if( n < 10) return false;
        int term = 0;
        int start = 10;

        while(n >= 0){
            if(term % 2 == 0){
                if(n >= start){
                    n = n - start;
                }
                else{
                    return false;
                }
            }
            else{
                if(n >= start){
                    n = n - start;
                }
                else{
                    return true;
                }
            }
            start--;
            term++;
        }
        return false;
    }
}