class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sd = new StringBuilder();

        for(String word : words){
            sd.append(word);
            if(sd.length() == s.length()){
                return sd.toString().equals(s);
            }
            if(sd.length() > s.length()){
                return false;
            }
        }
        return false;
    }
}