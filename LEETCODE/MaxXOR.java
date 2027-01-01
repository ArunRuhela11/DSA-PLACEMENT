/**
 * MaxXOR
 */
public class MaxXOR {

    public static void main(String[] args) {

        int[] arr= {3,10,6,25,10,8};
int max=0;
        for(int i=0;i<6;i++){
            for(int j=i+1;j<6;j++){

                int x= arr[i]^arr[j];
                if(x>max) max=x;
            }
        }    
        System.out.println(max);    
// int x= 25;
// int y= 5;
// int z=  x^y;
// System.out.print(z);
    }
    }


