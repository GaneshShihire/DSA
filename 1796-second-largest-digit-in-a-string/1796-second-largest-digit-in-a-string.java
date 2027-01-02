class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int sMax = -1;
        for(char c : s.toCharArray()) {
            if(c >= '0' && c <= '9') {
                int d = c - '0';
                if(d > max){
                    sMax = max;
                    max = d;
                }else if(d < max && d > sMax){
                    sMax = d;
                }
            }
        }
        return sMax;
    }
}