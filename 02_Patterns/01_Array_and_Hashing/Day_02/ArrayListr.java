import java.util.*;
class ArrayListr{
    public static void main(String[] args){
        ArrayList<String> list=new ArrayList<>();
        list.add("eat");
        list.add("tea");
        list.add("tae");
        char [] arr=list[].toCharArray();
        Collections.sort(arr);
        System.out.println(arr);
    }
}