class Solution {
    public int[] rotate(int[] nums, int k) {
        int n= nums.length;
        if(k%n==0){
            return nums;
        }
        k= k%n;
        int[] temp= new int[k];
        int j=k-1;
        for(int i=n-1; i> n-k-1; i--){
            temp[j]=nums[i];
            j--;
        }

        for(int i=n-1; i> k-1; i--){
            nums[i]= nums[i-k];
        }
        for(int i=0; i<k; i++){
            nums[i]= temp[i];
        }

        return nums;
    }
}