import java.util.*;
class ArraySubset {
    public static void main(String [] args){
        int[] a={10,5,2,23,19};   

        int[] b={19,5,3};  
        HashSet<Integer> set= new HashSet<>();
        for(int i=0; i<a.length; i++){
            int s=a[i];
            set.add(s);
        }
        for(int i=0; i<b.length; i++){
              int s=b[i];
              if(!set.contains(s)){
                 System.out.print("false");
              }
        }
        System.out.print("true");
    }
}