class Solution {
    public String replaceDigits(String s) {
        char [] str = s.toCharArray();
       

        for(int i=1;i<str.length;i+=2){
            int shift = str[i] - '0';
            str[i] = (char) (str[i - 1] + shift);
        }
        return new String(str);
    }
}