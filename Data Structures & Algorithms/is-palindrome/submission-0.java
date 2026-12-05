class Solution {
    public boolean isPalindrome(String s) {
        String formattedString = formatString(s);
        int i = 0;
        int j = formattedString.length()-1;
        while(i < j){
            if(formattedString.charAt(i) != formattedString.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public String formatString(String s){
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<s.length(); i++){
            if(s.charAt(i) >= 'a' && s.charAt(i) <= 'z'){
                sb.append(s.charAt(i));
            }
            if(s.charAt(i) >= 'A' && s.charAt(i) <= 'Z'){
                sb.append(Character.toLowerCase(s.charAt(i)));
            }
            if(s.charAt(i) >= '0' && s.charAt(i) <= '9'){
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}
