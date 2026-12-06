class Solution {
    public String resultingString(String s) {
        char[] arr = new char[26];
        char ch = 'a';
        for(int i = 0 ; i<26; i++){
            arr[i] = ch;
            ch++;
        }

        Stack<Character> st = new Stack<>();

        for(int i = 0; i<s.length(); i++){
            char ch1 = s.charAt(i);
            if(st.isEmpty()){
                st.push(ch1);
            }
            else{
                
                char temp1 = (char)(ch1 - 1);
                if(ch1 == 'a') temp1 = 'z';
                char temp2 = (char)(ch1 + 1);
                if(ch1 == 'z') temp2 = 'a';

                if(temp1 == st.peek() || temp2 == st.peek()){
                    st.pop();
                }
                else{
                    st.push(ch1);
                }
            }
        }

        if(st.isEmpty()) return "";
        

        StringBuilder sb = new StringBuilder();
        Stack<Character> temp = new Stack<>();

        while(st.size() > 0){
            temp.push(st.pop());
        }

        while(temp.size() > 0){
            sb.append(temp.pop());
        }
        return sb.toString();

    }
}