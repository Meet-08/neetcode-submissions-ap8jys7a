class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int l = 0;
        int r = arr.length - 1;
        List<Integer> res = new ArrayList();

        if(r - l + 1 <= k){
            for(int n : arr){
                res.add(n);
            }
            return res;
        }

        while(r - l + 1 > k){
            if(Math.abs(arr[l] - x) <= Math.abs(arr[r] - x)){
                r--;
            }else{
                l++;
            }
        }

        for(int i = l; i <= r; i++){
            res.add(arr[i]);
        }

        return res;
    }
}