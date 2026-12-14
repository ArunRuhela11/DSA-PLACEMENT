// package LEETCODE;

/**
 * MinAvg
 */
public class MinAvg {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long  avg=0;
        long sum=0;
        
           int idx=0;
        long[] pref= new long[n];
       long[] suff= new long[n];        

            
             suff[n-1]=0;
             pref[0]=nums[0];

              int j=n-2;
              int k=n-1;
        for(int i=1;i<n;i++){
            pref[i]= pref[i-1]+nums[i];
        }

        for(int i=n-2;i>=0;i--)
          suff[i]= suff[i+1]+nums[i+1];

          long cnt= Long.MAX_VALUE;

        for(int i=1;i<=n;i++){
            int f= i+1;
            
            //  if(i==n) l=1;
            avg= pref[i-1]/i;
            sum=  (i == n) ? 0 : suff[i-1] / (n-i);
            
            long diff= Math.abs(avg-sum);
           if(diff<cnt){
            cnt=diff;
            idx=i-1;
           }     
}  

return idx;
        
        
    }
    public static void main(String[] args) {
        int[] nums= {1,3,5,7,8,5};
        // minimumAverageDifference();
        System.out.println();
    }
}

    
