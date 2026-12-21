class Solution {
    public boolean isPalindrome(String s) {
        int l = 0;
        int r = s.length() - 1 ;

        while (l <= r){
            char left = s.charAt(l);
            char right = s.charAt(r);
            if (Character.toLowerCase(left) == Character.toLowerCase(right))  {
                l++;
                r--;
                continue;
            }
            else if (!Character.isLetterOrDigit(left)) l++;
            else if (!Character.isLetterOrDigit(right)) r--;
            else return false;
        }

        return true;
    }
}
