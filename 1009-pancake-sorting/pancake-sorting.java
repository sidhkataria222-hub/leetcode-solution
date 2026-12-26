
class Solution {

    public List<Integer> pancakeSort(int[] arr) {

        List<Integer> ans = new ArrayList<>();
        int n = arr.length;

        for (int curr = n; curr > 1; curr--) {

            int maxIndex = 0;

            
            for (int i = 0; i < curr; i++) {
                if (arr[i] > arr[maxIndex]) {
                    maxIndex = i;
                }
            }

            
            if (maxIndex == curr - 1) {
                continue;
            }

            
            if (maxIndex != 0) {
                reverse(arr, maxIndex + 1);
                ans.add(maxIndex + 1);
            }

            
            reverse(arr, curr);
            ans.add(curr);
        }

        return ans;
    }

    private void reverse(int[] arr, int k) {

        int left = 0;
        int right = k - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}
