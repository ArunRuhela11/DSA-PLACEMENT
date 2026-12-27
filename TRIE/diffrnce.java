public class diffrnce{
   
    public static void main(String[] args) {
        int[] arr= {1,2,3};
        
                  int sum=0;
        for(int i=0;i<3;i++){
            int  min= arr[i];
            int max=arr[i];
  

for(int j=i;j<3;j++){
    if(arr[j]>max) max= arr[j];
    if(arr[j]<min) min= arr[j];
    //   int diff= Math.abs(arr[i]-arr[i+1]);
    int diff= (max-min);
    sum+=diff;
            
        // System.out.print(diff+" ");
    }
}
System.out.println(sum);
}}