class Solution {
    public int[] twoSum(int[] arr, int target) {
        int l = 0;
        int r = arr.length - 1;

        while (l < r){
            if (arr[l] + arr[r] > target){
                r--;
            }else if (arr[l] + arr[r] < target){
                l++;
            }else if (arr[l] + arr[r] == target){
                return new int[] {l + 1, r + 1};
            }
        }
        return new int[] {};
    }
}
