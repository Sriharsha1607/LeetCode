class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder pref = new StringBuilder();
        for(String word : words){
            pref.append(word);
            if(pref.toString().equals(s)){
                return true;
            }
            if(pref.length() >= s.length()){
                return false;
            }
        }
        return false;
    }
}