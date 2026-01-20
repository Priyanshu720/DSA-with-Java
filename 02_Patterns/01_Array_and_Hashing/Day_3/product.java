import java.util.*;
class product {
    public static void main(String[] args){
        int [] nums={0,0};
        
        HashMap<Integer,Integer> map=new HashMap<>();
        int [] f=new int[nums.length];
        for(int i=0; i<nums.length; i++){
            int p=1;
            for(int s=0; s<nums.length; s++){
                if(i!=s){
                   p= nums[s]*p;
                }
                
            }f[i]=p;
        }
        for(int i: f){
        System.out.print(i);}
    }
}