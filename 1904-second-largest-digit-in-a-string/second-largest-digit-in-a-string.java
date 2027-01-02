class Solution {
    public int secondHighest(String s) {
        int arr[] = new int[s.length()];
        int k = 0;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                arr[k] = s.charAt(i) - '0';
                k++;
            }
        }
        Arrays.sort(arr, 0, k);
        for (int j = k - 1; j > 0; j--) {
            if (arr[j] != arr[j - 1]) {
                return arr[j - 1];
            }
        }
        return -1;
    }
}