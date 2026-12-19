class Solution {
    public int getSum(int a, int b) {
        
        // lets hold ou number to zero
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

    }
}
