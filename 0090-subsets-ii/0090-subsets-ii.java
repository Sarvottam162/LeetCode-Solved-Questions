class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> fList = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        Arrays.sort(nums);
        helper(0 , nums , fList , curr);
        return fList;
    }

    public void helper(int idx , int[] arr , List<List<Integer>> fList , List<Integer> curr){
            
        fList.add(new ArrayList<>(curr));

        for(int i = idx ; i<arr.length; i++){
            if(i != idx && arr[i] == arr[i-1]) continue;
            curr.add(arr[i]);
            helper(i + 1 , arr , fList , curr);
            curr.remove(curr.size()-1);
        }
    }
}