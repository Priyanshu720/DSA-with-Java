import java.util.*;
class ValidAnagram{
    public static void main(String[] args){
        String s="anagram";
        String t="nagaram";
        HashMap<Character,Integer> map=new HashMap<>();
        if(s.length()!=t.length()){
            System.out.print("false");
            
        }
        else{
        for(int i=0; i<s.length(); i++){
            if(map.containsKey(s.charAt(i))){
                map.put(s.charAt(i),map.get(s.charAt(i))+1);
            }
            else{
                map.put(s.charAt(i),1);
            }
        }
        for(int i=0; i<t.length(); i++){
            if(!map.containsKey(t.charAt(i))){
            System.out.print("false");
            break;}
           
                map.put(t.charAt(i), map.get(t.charAt(i))-1);
            
            if(map.get(t.charAt(i))<=0){
                System.out.print("false");
                break;
            }
        }}
        System.out.print("true");
            }
}