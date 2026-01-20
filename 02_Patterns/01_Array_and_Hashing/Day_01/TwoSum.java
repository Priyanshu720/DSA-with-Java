import java.util.*;
class TwoSum{
   public static void main(String[] args){ 
    int [] arr={2,11,7,13};
    HashMap<Integer,Integer> nums=new HashMap<>();
    int T=9;
    for(int i=0; i<arr.length; i++){
        int r=T-arr[i];
              if(nums.containsKey(r)){             
                System.out.print(nums.get(r)+ " "+ i);
              }
              else{
                nums.put(arr[i],i);
              }
    }
}}