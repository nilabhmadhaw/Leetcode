class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if(words.length != pattern.length()){
            return false;
        }
        HashMap<Character, String> charmap = new HashMap<>();
        HashMap<String, Character> stringmap = new HashMap<>();
    for(int i=0; i<pattern.length(); i++){
        char ch = pattern.charAt(i);
        String word = words[i];
        if(charmap.containsKey(ch)){
            if(!charmap.get(ch).equals(word)){
                return false;
            }
        }
            else{
                charmap.put(ch, word);
            }
            if(stringmap.containsKey(word)){
                if(stringmap.get(word)!=ch){
                    return false;
                }
            }
                else{
                    stringmap.put(word, ch);
                }
            
        }
    return true;
    }
}