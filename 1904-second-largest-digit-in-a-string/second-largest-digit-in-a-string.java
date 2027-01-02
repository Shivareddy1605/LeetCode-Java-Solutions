class Solution {
    public int secondHighest(String s) {
        int fm=-1;
        int sm=-1;
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(c >='0' && c<='9'){
                int digit = c-'0';
                if(digit>fm && digit > sm){
                    sm=fm;
                    fm=digit;
                }else if(digit < fm && digit > sm){
                    sm=digit;
                }
            }
        }
        return sm;
    }
}