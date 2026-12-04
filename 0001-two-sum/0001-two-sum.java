class Solution {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> complementMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int complement = target - num;

            if (complementMap.containsKey(complement)) {

                return new int[] { complementMap.get(complement), i };
            }

            complementMap.put(num, i);
        }

        return new int[] {};

    }
}