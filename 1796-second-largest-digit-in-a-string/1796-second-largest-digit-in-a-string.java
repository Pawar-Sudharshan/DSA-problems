class Solution {
    public int secondHighest(String s) {
        int[] cnt = new int[2];
        cnt[0] = cnt[1] = -1;
        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                int n = ch - '0';
                if (n == cnt[1]) continue;   
                if (n > cnt[1]) {                 
                    cnt[0] = cnt[1];
                    cnt[1] = n;
                } else if (n > cnt[0]) {        
                    cnt[0] = n;
                }
            }
        }
        return cnt[0];
    }
}