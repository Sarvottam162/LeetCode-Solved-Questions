class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;

        int n = s.length();

        for(int i = 0; i<n; i++){
            char ch = s.charAt(i);

            if(ch >= '0' && ch <= '9'){
                int num  = ch - '0';
                if(num != largest){
                    if(num >= largest && num >= secondLargest){
                    secondLargest = largest;
                    largest = num;
                    }
                     else if(num >= secondLargest){
                    secondLargest = num;
                    }
                }
            }
        }
        if(secondLargest == largest) return -1;
        return secondLargest;
    }
}