import java.util.*;
class LowHigh{
    public static void main(String[] args){
        int [] arr={10,12,11,15};
        int low =10;
        int p=15;
        HashSet <Integer> set=new HashSet<>();
        for(int i:arr){
            set.add(i);
            
            
        }
         for(int i=low; i<=p; i++){
           if(set.contains(i)) {
            set.remove(i);}
            else{
                set.add(i);
            }
        }
        System.out.println(set);
    }
}