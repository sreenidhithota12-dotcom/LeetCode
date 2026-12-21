class Solution {
    public int countPrefixes(String[] words, String s) {
        List<String> l = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){

            sb.append(s.charAt(i));
            l.add(sb.toString());
        }
        int ans=0;
        for(String s1:words){
            if(l.contains(s1)) ans++;
        }
        return ans;
    }
}