import java.util.*;
class ValidPalindrome {
    public static void main(String[] args){
        String s=",";
        System.out.println(s);
        String clean = s.replaceAll("[^a-zA-Z0-9]","");
        System.out.println(clean);
        int i=0;
        boolean p=false;
        int j=clean.length()-1;
        while(i<=j){
           if(clean.charAt(i)!=clean.charAt(j)){
               System.out.print("Not Palindrome");
               p=false;
               break;
           }
            if(clean.charAt(i)==clean.charAt(j)){
                 p=true;
            }
        
            i++;
            j--;

        }
        if(p==true){
        System.out.print("Palindrome");
        }  
        
    }
}