class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> s = new HashSet<>();
        int j = 0;

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];

            if ((i - j) > k) {
                s.remove(nums[j]);
                j++;
            }

            if (s.contains(num))
                return true;

            s.add(num);
        }

        return false;
    }
}