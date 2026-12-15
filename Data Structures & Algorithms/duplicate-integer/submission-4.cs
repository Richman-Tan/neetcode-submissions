public class Solution {
    public bool hasDuplicate(int[] nums) {
        HashSet<int> variable = new HashSet<int> (nums);
        return variable.Count != nums.Length;
    }
}