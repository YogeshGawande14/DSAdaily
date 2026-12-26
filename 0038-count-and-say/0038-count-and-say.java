class Solution {
    public String countAndSay(int n) {
        String result = "1";

        for (int i = 1; i < n; i++) {
            StringBuilder next = new StringBuilder();
            int j = 0;

            while (j < result.length()) {
                int k = j;

                while (k < result.length()
                        && result.charAt(k) == result.charAt(j)) {
                    k++;
                }

                next.append(k - j).append(result.charAt(j));
                j = k;
            }

            result = next.toString();
        }

        return result;
    }
}