import java.util.*;
class MostFraquentChar{
    public static void main(String[] args){
        String s="testsample";
        HashMap<Character, Integer> map=new HashMap<>();
        for(int i=0; i<s.length(); i++){
           char r=s.charAt(i);
            if(map.containsKey(r)){
                  
                    int e=map.get(r);
                    e=e+1;
                    map.put(r,e);
            }
            else{
                map.put(r,1);
            }
        }

        System.out.println(map); 
    }
}