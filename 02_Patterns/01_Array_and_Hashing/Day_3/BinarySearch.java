import java.util.*;
class BinarySearch{
    public static void main(String[] args){
        int [] nums ={1,1,1,2,2,3};
        int k=2;
         HashMap<Integer,Integer> map= new HashMap<>();
         ArrayList<Integer> arr=new ArrayList<>();
        for(int i=0; i<nums.length; i++){
            int n= nums[i];
            if(map.containsKey(n)){
            map.put(n,map.get(n)+1);}
            else{
                map.put(n,1);
            }
        }
       
        for(int n: map.KeySet()){
           
        }
        System.out.print(map);
    }
    }