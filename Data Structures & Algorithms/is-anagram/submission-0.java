class Solution {
    public boolean isAnagram(String s, String t) {
        char[] sChars=s.toCharArray();
        char[] tChars=t.toCharArray();

        Arrays.sort(sChars);
        Arrays.sort(tChars);

        String newS=new String(sChars);
        return  newS.equalsIgnoreCase(new String(tChars));

    }
}
