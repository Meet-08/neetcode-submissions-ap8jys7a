/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */

class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int low = 1;
        int high = mountainArr.length() - 2;
        int peakIdx = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midEl = mountainArr.get(mid);
            int leftEl = mountainArr.get(mid - 1);
            int rightEl = mountainArr.get(mid + 1);

            if (leftEl < midEl && midEl > rightEl) {
                peakIdx = mid;
                break;
            }

            if (leftEl < midEl && rightEl > midEl) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        int leftIdx = binarySearch(mountainArr, 0, peakIdx, target, true);
        if (leftIdx != -1)
            return leftIdx;

        return binarySearch(mountainArr, peakIdx + 1, mountainArr.length() - 1, target, false);
    }

    int binarySearch(MountainArray arr, int low, int high, int target, boolean isAsc) {
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int val = arr.get(mid);

            if (val == target)
                return mid;

            if (isAsc) {
                if (val < target) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            } else {
                if (val < target) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
        }

        return -1;
    }
}