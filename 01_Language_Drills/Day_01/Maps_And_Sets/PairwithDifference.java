import java.util.*;
class PairwithDifference{
    public static void main(String[] args){
        int [] arr={1,4,1,4,5};
        int k=3;
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int c: arr){
            if(!map.containsKey(c)){
                map.put(c,1);
            }
            else{
                map.put(c,map.get(c)+1);
            }
        }
        int pair=0;
        for(int ele: map.keySet()){
            int rem1=ele-k;
            int rem2=ele+k;
            if(map.containsKey(rem1)){
               pair +=(map.get(ele))*(map.get(rem1));
            }
             if(map.containsKey(rem2)){
               pair +=(map.get(ele))*(map.get(rem2));
            }
        }
        pair /=2;
        System.out.print(pair);
    }
}