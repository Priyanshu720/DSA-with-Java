import java.util.*;
class FruitBasketG{
    public static void main(String[] args){
        String [][] s={{"Apple","Red"},{"Banana","Yellow"},{"Chery", "Red"},{"Lemon","Yellow"}};
        HashMap<String,List<String>> c=new HashMap<>();
        for(int i=0; i<s.length; i++){
            String fruit=s[i][0];
            ArrayList<String> u = new ArrayList<>();
             u.add(fruit);
            String color=s[i][1];
            if(c.containsKey(color)){
                c.get(color).add(fruit);
            }
            else{
                c.put(color,u);
            }
        }
        System.out.print(c);
    }
}