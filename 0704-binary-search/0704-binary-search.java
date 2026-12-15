class Solution {

    public int search(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;

        return binarySearch(nums, target, start, end);
    }

    public int binarySearch(int[] nums, int target, int start, int end) {

        // Base condition
        if (start > end) {
            return -1;
        }

        // Calculate middle index
        int mid = start + (end - start) / 2;

        if (nums[mid] == target) {
            return mid;
        }
        else if (target > nums[mid]) {
            return binarySearch(nums, target, mid + 1, end);
        }
        else {
            return binarySearch(nums, target, start, mid - 1);
        }
    }
}

