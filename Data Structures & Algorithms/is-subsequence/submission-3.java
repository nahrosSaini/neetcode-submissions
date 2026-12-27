class Solution {
    public boolean isSubsequence(String s, String t) {

        int index=0;

        if(s.length()==0){
            return true;
        }

        if(s.length() > t.length()){
            return false;
        }

        for(int i=0;i<t.length();i++){

            if(t.charAt(i)==s.charAt(index)){
                index++;
            }

            if(index==s.length()){
                break;
            }
        }

        return index==s.length();
        
    }
}