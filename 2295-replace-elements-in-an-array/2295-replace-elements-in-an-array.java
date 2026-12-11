class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        int n = nums.length;
        
        HashMap<Integer,Integer> hm = new HashMap<>();

        for(int i = 0; i < n; i++){

            hm.put(nums[i],i);
        }

        for(int [] op : operations){

            int oldValue = op[0];
            int newValue = op[1];

            int idx = hm.get(oldValue);

              nums[idx] = newValue;

              hm.remove(oldValue);

              hm.put(newValue,idx);

        }

       return nums;
        
    }
}