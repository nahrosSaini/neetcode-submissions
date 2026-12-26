class Solution {
    public long minEnd(int n, int x) {
        
        long result=x;

        long lastN=n-1;

        long bit=1;

        while(lastN > 0){

            if( (result & bit) == 0){  // check if bit is set or not from left to right
                // if not set then lets set it.
                if( (lastN & 1) ==1){ // if the bit of last number is set
                    // then lets set the bit of result
                    result= result | bit;
                } 

                lastN >>=1;
            }

            bit <<=1;

        }
        return result;
    }
}