class Solution {
    public int trap(int[] arr) {
        int n = arr.length;
        int[] maxLeft = new int[n];
        maxLeft[0] = arr[0];
        for (int i = 1; i < n; i++) {
            maxLeft[i] = Math.max(maxLeft[i - 1], arr[i]);
        }

        int[] maxRight = new int[n];
        maxRight[n-1] = arr[n-1];
        for (int i = n-2; i >= 0; i--){
            maxRight[i] = Math.max(maxRight[i+1], arr[i]);
        }
        int[] water = new int[n];
        for (int i =0; i < n; i++){
            water[i] = Math.min(maxLeft[i], maxRight[i]) - arr[i];
        }
        int result = 0;
        for (int i =0; i<n;i++){
            result += water[i];
        }

        return result;
    
    }
}
