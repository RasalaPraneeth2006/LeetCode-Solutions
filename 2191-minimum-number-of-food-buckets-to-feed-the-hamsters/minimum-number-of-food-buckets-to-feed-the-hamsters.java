class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0;
        char[] arr = hamsters.toCharArray();

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // Already fed by a bucket placed to the left
                if (i - 1 >= 0 && arr[i - 1] == 't') {
                    continue;
                }
                // Prefer placing bucket to the right so it can also feed i + 2 later
                if (i + 1 < n && arr[i + 1] == '.') {
                    count++;
                    arr[i + 1] = 't';
                } else if (i - 1 >= 0 && arr[i - 1] == '.') {
                    count++;
                    arr[i - 1] = 't';
                } else {
                    return -1;
                }
            }
        }

        return count;
    }
}