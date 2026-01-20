import java.util.*;
class TwoSum{
    public static void main(String[] args){
        int [] arr={2,4,6,3,7,3,9};
        int t=12;
        HashSet<Integer> set=new HashSet<>();
        for(int i=0; i<arr.length; i++){
              int s=t-arr[i];
              if(set.contains(s)){
                System.out.println(arr[i]);
                System.out.println(s);
              }
              else{
                set.add(arr[i]);
              }
        }
    }
}