class Solution {
    public boolean checkIfPangram(String sentence) {
        sentence = sentence.replace(" ", "");
        if (sentence.length()<26) {
            return false;
        }
        boolean[] seen = new boolean[26];
        for (int i=0; i<sentence.length(); i++) {
            char ch = sentence.charAt(i);  // array is false by deafult, so seen means it's been checked
            seen[ch-'a'] = true;     // 'a'= 97, 'b'= 98,..., so we assign true, seen[0]=true, seen[1]=true,..
        }
        for (int i=0; i<26; i++) {
            if (seen[i]==false) {      
                return false;
            }
        } 
        return true;
    }
}