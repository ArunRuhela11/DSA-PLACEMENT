import java.util.*;
public class Frequency{
    public static void main(String[] args) {
        HashMap<Character,Integer> map= new HashMap<>();
        char[] arr= {'A','S','F','S','A','F','H','D','G'};

        for(char i:arr){
            map.put(i,map.getOrDefault(i, 0)+1);
            // System.out.println(map);
        }
        System.out.println(map);
    }
}