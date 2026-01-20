import java.util.*;
class HashMapBasics{
    public static void main(String[] args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("India", 110);
        map.put("USA",40);
        map.put("China",105);
        for(Map.Entry<String,Integer> s: map.entrySet()){
            System.out.print(s.getKey()+"   -->   ");
            System.out.println(s.getValue());
        }
    }
}