class Solution {
    public void reverseString(char[] s) {
        int f = 0;
        int e = s.length - 1;

      while(f < e){
        char t = s[f];
        s[f] = s[e];
        s[e] = t;

        f++;
        e--;
      }
    }
}