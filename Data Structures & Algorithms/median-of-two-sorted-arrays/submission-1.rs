impl Solution {
    pub fn find_median_sorted_arrays(nums1: Vec<i32>, nums2: Vec<i32>) -> f64 {
        let (a, b) = if nums1.len() <= nums2.len() {
            (&nums1[..], &nums2[..])
        } else {
            (&nums2[..], &nums1[..])
        };

        let (m, n) = (a.len(), b.len());
        let (mut low, mut high) = (0, m);

            while low <= high {
                let i = low + (high - low) / 2;
                let j = (m + n + 1) / 2 - i;

                let max_left1 = if i == 0 { i32::MIN } else { a[i - 1] };
                let min_right1 = if i == m { i32::MAX } else { a[i] };
                let max_left2 = if j == 0 { i32::MIN } else { b[j - 1] };
                let min_right2 = if j == n { i32::MAX } else { b[j] };


                if max_left1 <= min_right2 && max_left2 <= min_right1 {
                    if (m + n) % 2 == 1 {
                        return max_left1.max(max_left2) as f64;
                    }

                    return (max_left1.max(max_left2) as f64 + min_right1.min(min_right2) as f64) / 2.0;
                }else if max_left1 > min_right2 {
                    high = i - 1;
                }else{ 
                    low = i + 1;
                }
            }

            return 0.0;
    }
}
