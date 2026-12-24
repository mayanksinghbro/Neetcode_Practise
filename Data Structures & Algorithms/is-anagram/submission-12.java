class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) return false;

        HashMap<Character,Integer> hashs = new HashMap<>();
        HashMap<Character,Integer> hasht = new HashMap<>();

        if(s.length() != t.length()){
            return false;
        }

        for(int i=0;i<s.length();i++){
            hashs.put(s.charAt(i),hashs.getOrDefault(s.charAt(i),0)+1);
            hasht.put(t.charAt(i),hasht.getOrDefault(t.charAt(i),0)+1);

        }
        return hashs.equals(hasht);
    }
}
