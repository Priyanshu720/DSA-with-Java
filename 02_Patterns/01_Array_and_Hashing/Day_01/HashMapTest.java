import java.util.*;
class HashMapTest{
    public static void main(String[] args){
        HashMap<String,Integer> Studentroll= new HashMap<>();
        Studentroll.put("Priyanshu",14);
        Studentroll.put("Pawan",13);
        Studentroll.put("Jaikrit",4);
        Studentroll.put("Rahul",18);
        Studentroll.put("Prahlad",15);
          System.out.println(Studentroll.get("Jaikrit"));
          System.out.println(Studentroll.get("Jaikrit"));
        //   if(Studentroll.containsKey("Rahul")){
        //     System.out.print("Yeah it's there");
        //   }
        //   else{
        //     System.out.print("there is no Student which name is Rahul");
        //   }

    // }
    // int [] arr={10,20,30,40,50};
    // HashMap<Integer,Integer>  aalu=new HashMap<>();
    // for(int i=0; i<arr.length; i++){
    //     aalu.put(arr[i],i);
       
    // }
    //  System.out.println(aalu);
    
}}