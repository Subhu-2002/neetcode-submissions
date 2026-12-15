class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length()-1;
        s = s.toLowerCase().trim();

        while(left < right) {
            if(!isAlphaNumeric(s.charAt(left))) { 
                left++;
                continue;
            }
            if(!isAlphaNumeric(s.charAt(right))) {
                right--; 
                continue;
            }

            if(left < right && s.charAt(left) != s.charAt(right))
                return false;

            left++;
            right--;
        }

        return true;
    }

    boolean isAlphaNumeric(char ch) {
        return (ch >= 'a' && ch <= 'z') || 
               (ch >= 'A' && ch <= 'Z') || 
               (ch >= '0' && ch <= '9');
    }
}
