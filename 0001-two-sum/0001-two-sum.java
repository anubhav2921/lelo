class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> matches = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int match = target - nums[i];
            System.out.println(match);
            if (matches.containsKey(match)) {
                return new int[] {matches.get(match), i};
            } else {
                matches.put(nums[i], i);
            }
        }
        return new int[] {0};
    }
}