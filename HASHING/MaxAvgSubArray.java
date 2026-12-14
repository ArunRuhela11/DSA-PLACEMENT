// package SLIDING WINDOW;

public class MaxAvgSubArray {
    
    public static void main(String[] args) {
        int[] nums= {12,3,4,5,6,7,9};
        int k=4;
      int n=7;
        int max=0;


        int sum=0;

        for(int i=0;i<4;i++){
            sum+=nums[i];
        }

              
// if(k==7) return max/k;
    for(int i=1;i<=n-k;i++){

        sum= sum-nums[i-1]+nums[k-1+i];
        if(sum>max){
            max=sum;

        }
       }  System.out.println(max);
    //    return max/k;
    }}



    