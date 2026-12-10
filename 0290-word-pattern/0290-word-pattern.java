class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if(pattern.length()!=words.length) return false;
        HashMap<String, Character> h1 = new HashMap<>();
        HashMap<Character, String> h2 = new HashMap<>();
        for(int i=0;i<pattern.length();i++){
            String w=words[i];
            char ch=pattern.charAt(i);
            if(h1.containsKey(w) && h1.get(w)!=ch) return false;
            if(h2.containsKey(ch) && !h2.get(ch).equals(w)) return false;
            h1.put(w,ch);
            h2.put(ch,w);
        }
        return true;
    }
}