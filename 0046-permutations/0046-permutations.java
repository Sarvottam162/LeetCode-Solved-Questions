// class Solution {
//     public List<List<Integer>> permute(int[] nums) {
//         List<List<Integer>> fl = new ArrayList<>();
//         backtracking(nums , fl , new ArrayList<>());
//         return fl;
//     }
//     public void backtracking(int[] nums ,List<List<Integer>> fl , ArrayList<Integer> cl){

//         if(cl.size() == nums.length){
//             fl.add(new ArrayList<>(cl));
//         }
//         for(int i = 0; i<nums.length; i++){
//             // check cl
//             if(cl.contains(nums[i])) continue; // skip kardo id exist
//             //choose
//             cl.add(nums[i]);
//             //recursion
//             backtracking(nums ,fl ,cl);
//             //unchoose
//             cl.remove(cl.size() - 1);
//         }
//     }
// }

//stiver with extra space 
// class Solution {

//     List<List<Integer>> fList = new ArrayList<>();

//     public List<List<Integer>> permute(int[] nums) {
//         int n = nums.length;
//         boolean[] checkArray = new boolean[n];
//         List<Integer> curr = new ArrayList<>();

//         helper(nums , checkArray , curr);

//         return fList;
//     }

//         public void helper(int[] arr , boolean[] checkArray , List<Integer> curr){
//             if(curr.size() == arr.length){
//                 fList.add(new ArrayList<>(curr));
//                 return;
//             }
//             for(int i = 0 ; i<arr.length; i++){
//                 if(checkArray[i] != true){
//                     checkArray[i] = true;
//                     curr.add(arr[i]);
//                     helper(arr , checkArray , curr);
//                     curr.remove(curr.size() - 1);
//                     checkArray[i] = false;
//                 }
//             }
//         }
// }


//stiver without  extra space  just by swaping;
class Solution {
     List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
       
        helper(0 , nums);

        return ans;
    }

    public void helper(int idx , int[] nums){

        if(idx == nums.length){
            List<Integer> curr = new ArrayList<>();

            for(int i = 0 ; i < nums.length; i++){
                curr.add(nums[i]);
            }
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i = idx; i<nums.length; i++){

            swap(i , idx ,nums);
            helper(idx + 1 , nums);
            swap(i , idx , nums);
        }
    }

    public void swap(int a , int b , int[] arr){
        int temp = arr[a] ;
        arr[a] = arr[b];
        arr[b] = temp;
        return;
    }
}
