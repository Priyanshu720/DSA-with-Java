import java.util.*;
class GroupAnagrams{
    public static void main(String[] args){
          String[] arr={"eat","tea","tan","ate","nat","bat"};
          HashMap<String,List<String>> map=new HashMap<>();
            
          for(int i=0; i<arr.length; i++){
           char[] c =arr[i].toCharArray();
           Arrays.sort(c);
           String p=String.valueOf(c);
           
           if(map.containsKey(p)){
                map.get(p).add(arr[i]);

           }
           else{
            ArrayList<String> list = new ArrayList<>();
    list.add(arr[i]);
    map.put(p, list);
           }
          }
          System.out.print(map);
    }
    
}