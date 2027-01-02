class Solution {
    public void sortColors(int[] nums) {
         int left = 0;
        int current = 0;
        int right = nums.length -1;

        while(current <= right)
        {
            if(nums[current] == 0){
                int temp = nums[left];
                nums[left] = nums[current];
                nums[current] = temp;
                left++;
                current++;
            }
            else if(nums[current] == 1){
                current++;
            }
            else{
                int temp = nums[right];
                nums[right] = nums[current];
                nums[current] = temp;
                right--;
                
            }
        }
    }
}