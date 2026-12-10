class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> vI = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            vI.put(nums[i],i);
        }
        for(int[] op : operations){
            int olVal = op[0];
            int newVal = op[1];
            
            int idx = vI.get(olVal);
            nums[idx] = newVal;

            vI.remove(olVal);
            vI.put(newVal, idx);
        }
        return nums;
    }
}