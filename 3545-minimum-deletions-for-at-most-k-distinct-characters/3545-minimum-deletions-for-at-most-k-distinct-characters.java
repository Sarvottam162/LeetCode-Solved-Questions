class Solution {
    public int minDeletion(String s, int k) {
        int[] charArray = new int[26];       
        ArrayList<Integer> li = new ArrayList<>();

        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);
            charArray[ch-'a']++;
        }

        
        Arrays.sort(charArray);
        for(int i = 0 ; i < 26; i++){
            if(charArray[i] != 0) li.add(charArray[i]);
        }
        Collections.sort(li);
        int count = 0;
        for(int i = 0 ; i<li.size() -  k ; i++){
            count += li.get(i);
        }
        return count;
    }
}