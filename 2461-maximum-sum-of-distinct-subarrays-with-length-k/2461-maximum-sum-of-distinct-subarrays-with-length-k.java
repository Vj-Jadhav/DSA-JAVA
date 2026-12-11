class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        int n = nums.length;

        HashSet<Integer> set = new HashSet<>();
        
        long sum = 0;

        int left = 0;

        long maxSum = 0;

        for(int right = 0; right<n; right++){
          
          while(set.contains(nums[right])){
             
               sum -= nums[left];

               set.remove(nums[left]);
               
               left++;
          }

          set.add(nums[right]);
          sum += nums[right];

          if(right - left + 1 > k){
            
            sum -= nums[left];

            set.remove(nums[left]);

            left++;

          }

          if(right - left + 1 == k){

                 maxSum = Math.max(maxSum,sum);
          }



            
        }
       
        
        return maxSum;
    }
}