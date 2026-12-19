class Solution {
    public int reverse(int x) {
       
       // Lets find the max and min number posssible for integer
       int reversedInteger=0;

       while(x != 0){

        // find the last digit:
        int lastDigit= x % 10;

        x= x / 10;

        // lets check for overflow higher side
        if((reversedInteger > Integer.MAX_VALUE/10)
         || (reversedInteger == (Integer.MAX_VALUE/10) && lastDigit > (Integer.MAX_VALUE % 10))){
            return 0;
         }
        
        // lets check the overflow on lower side

        if((reversedInteger < Integer.MIN_VALUE/10)
         || (reversedInteger == (Integer.MIN_VALUE/10) && lastDigit < (Integer.MIN_VALUE % 10 ))){
            return 0;
         }

        reversedInteger= (reversedInteger * 10) + lastDigit;

       }

       return reversedInteger;
    }
}
