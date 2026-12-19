class Solution {
    public int getSum(int a, int b) {

        // Here is updated logic
        // the intituation for this comes from our bitwise table.
        // carry is possible only when both bit at ith position are 1. And on & operator return 1 in that case.
        // hence we will use & operation to find the carry. 
        // carry is required to be added only to the next number hence we will left shift the number by 1.
        // For not carry operation we can use XOR.
        while(b!=0){
            int temp= (a & b) << 1;
            a=a ^ b;
            b=temp;
        }

        return a;


        // Below code use + and - but we dont to use them to solve this question.
        
        /* lets hold ou number to zero
        int sum=0;
        int carry=0;

        for(int i=0;i<32;i++){
            
            int temp=carry;

            if((a & 1<<i) !=0){
                temp+=1;
            }

            if((b & 1<<i) !=0){
                temp+=1;
            }
          
            if( temp % 2 > 0){                
                sum=sum | 1<<i;

            }

            carry=temp/2;          
        }

        return sum;

        */

    }
}
