import java.util.*;
class Stringshort{
    public static void main(String[] args){
        String s="silent";
        String t="listen";
        char[] c=s.toCharArray();
        Arrays.sort(c);
        String sorted=new String(c);
        System.out.println(sorted);
    }
}