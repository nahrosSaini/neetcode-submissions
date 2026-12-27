class Solution {
    public int[] replaceElements(int[] arr) {
        
        int size=arr.length;
        
        if(size<=0){
            return arr;
        }

        int maxNumber=-1;

        for(int i=size-1; i>=0 ;i--){
            int temp=arr[i];
            arr[i]=maxNumber;

            if(temp>maxNumber){
                maxNumber=temp;
            }
        }

        return arr;

    }
}