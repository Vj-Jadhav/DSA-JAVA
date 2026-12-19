class Solution {
    public List<Integer> majorityElement(int[] nums) {

        ArrayList<Integer> list = new ArrayList<>();

        HashMap<Integer,Integer> hm = new HashMap<>();

        int n = nums.length;


        for(int i = 0; i < n ; i++){

           

                hm.put(nums[i],hm.getOrDefault(nums[i], 0) + 1);
            
        }

        for(int i : hm.keySet()){

             if(hm.get(i) > n/3){

                list.add(i);
             }
        }


    return list;
        
    }
}