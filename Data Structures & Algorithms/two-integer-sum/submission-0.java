class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] returnedArray = new int[2];

        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    returnedArray[0] = i;
                    returnedArray[1] = j;
                    return returnedArray;
                }
            }
        }
       
        return null; 
    }
}
