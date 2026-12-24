class Solution {
    public void func(List<String> list, String num, int ind, int target, long ans, long prev, StringBuilder s) {
        if (ind == num.length()) {
            if (ans == target) {
                list.add(s.toString());
            }
            return;
        }
        long digit = 0;
        int len = s.length();

        for (int i = ind; i < num.length(); i++) {
            if (i > ind && num.charAt(ind) == '0') {
                break;
            }
            digit = digit * 10 + (num.charAt(i) - '0');

            if (ind == 0) {
                s.append(digit);
                func(list, num, i + 1, target, digit, digit, s);
                s.setLength(len);
            } else {
                // Addition
                s.append('+').append(digit);
                func(list, num, i + 1, target,
                        ans + digit, digit, s);
                s.setLength(len);
                // Subtraction
                s.append('-').append(digit);
                func(list, num, i + 1, target,
                        ans - digit, -digit, s);
                s.setLength(len);
                // Multiplication
                s.append('*').append(digit);
                func(list, num, i + 1, target,
                        ans - prev + (prev * digit),
                        prev * digit, s);
                s.setLength(len);
            }
        }
    }

    public List<String> addOperators(String num, int target) {
        List<String> list = new ArrayList<>();
        StringBuilder s = new StringBuilder();
        func(list, num, 0, target, 0, 0, s);
        return list;
    }
}