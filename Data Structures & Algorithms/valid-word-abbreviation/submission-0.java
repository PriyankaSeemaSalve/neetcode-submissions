class Solution {
    public boolean validWordAbbreviation(String word, String abbr) {
        int i = 0; //pointer for word
        int j = 0; //pointer for abbr

        while(i < word.length() && j < abbr.length()){
            char c = abbr.charAt(j);

            if(Character.isDigit(c)){
                if(c == '0'){
                    return false;
                }

                int skip = 0;
                while(j < abbr.length() && Character.isDigit(abbr.charAt(j))){
                    skip = skip * 10 + (abbr.charAt(j) - '0');
                    j++;
                }

                i = i + skip;

            }else{
                if(word.charAt(i) != c){
                    return false;
                }
                i++;
                j++;
            }
        }

        return i == word.length() && j == abbr.length();
    }
}