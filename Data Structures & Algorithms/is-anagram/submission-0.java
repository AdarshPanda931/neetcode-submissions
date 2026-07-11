class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        int[] numArr = new int[26];//empty array
        for(int i =0; i<s.length(); i++){
            numArr[s.charAt(i)-'a']++;
            numArr[t.charAt(i)-'a']--;
        }
        for(int a:numArr){
            if(a!=0)return false;
        }
        return true;
    }
}
