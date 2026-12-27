class Solution {
    public String mergeAlternately(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        String result = "";

        int i = 0;
        int j = 0;

        while(i < n && j < m){
            result = result + word1.charAt(i);
            result = result + word2.charAt(j);
            i++;
            j++;
        }

        while(i < n){
             result = result + word1.charAt(i);
             i++;
        }

         while(j < m){
             result = result + word2.charAt(j);
             j++;
        }

        return result;
        
    }
}