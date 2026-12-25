class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>>result=new ArrayList<>();
        List<Integer>curr=new ArrayList<>();
        generateSubsets(0,nums,result,curr);
        return result;

    }
    public void generateSubsets(int i,int nums[],List<List<Integer>>result,List<Integer>curr){
        if(i==nums.length){
            result.add(new ArrayList<>(curr));
            return;
        }
        //include
        curr.add(nums[i]);
        generateSubsets(i+1,nums,result,curr);

        //undo
        curr.remove(curr.size()-1);

        //exclude
        generateSubsets(i+1,nums,result,curr);

    }
}