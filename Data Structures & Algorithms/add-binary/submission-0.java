class Solution {
    public String addBinary(String a, String b) {

        StringBuilder result=new StringBuilder();
        
        int sizeOfA=a.length()-1;
        int sizeOfB=b.length()-1;

        int carry=0;

        while(sizeOfA>=0 || sizeOfB>=0 || carry>0){

            int sum=carry;

            if(sizeOfA>=0){
                sum+=a.charAt(sizeOfA--) - '0';
            }

            if(sizeOfB >=0){
                sum+=b.charAt(sizeOfB--) - '0';
            }

            result.append(sum%2);
            carry=sum/2;
        }

        return result.reverse().toString();
    }
}