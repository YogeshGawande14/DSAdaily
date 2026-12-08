class Solution {

    List<String> result = new ArrayList<>();

    public List<String> addOperators(String num, int target) {
        dfs(num, target, 0, "", 0, 0);
        return result;
    }

    private void dfs(String num, int target,
                     int index,
                     String path,
                     long value,
                     long lastOperand) {

        if (index == num.length()) {
            if (value == target) {
                result.add(path);
            }
            return;
        }

        for (int i = index; i < num.length(); i++) {

            if (i != index && num.charAt(index) == '0')
                break;

            String currStr = num.substring(index, i + 1);
            long currNum = Long.parseLong(currStr);

            if (index == 0) {

                dfs(
                    num,
                    target,
                    i + 1,
                    currStr,
                    currNum,
                    currNum
                );

            } else {

                dfs(
                    num,
                    target,
                    i + 1,
                    path + "+" + currStr,
                    value + currNum,
                    currNum
                );

                dfs(
                    num,
                    target,
                    i + 1,
                    path + "-" + currStr,
                    value - currNum,
                    -currNum
                );

                dfs(
                    num,
                    target,
                    i + 1,
                    path + "*" + currStr,
                    value - lastOperand + (lastOperand * currNum),
                    lastOperand * currNum
                );
            }
        }
    }
}