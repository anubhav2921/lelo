class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
        int sum = 0;

        int partsum = 0;
        int count = 0;
       for (int n: arr){
            sum +=n;
        }
        int target = sum/3;
        if(sum%3!=0){
            return false;
        }

        for(int i=0; i<arr.length; i++ ){
            partsum = partsum + arr[i];
            if(partsum == target){
                partsum = 0;
                count++;  
        }
        }
         if (count == 3 ||count > 3 ){
                return true;
            
        } 
        return false;

    }
}