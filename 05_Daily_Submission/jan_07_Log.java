


                                        // Container With Most Water


// import java.util.*;
// class ContainerWithMostWater{
//     public static void main(String[] args){
//         int[] arr={1,8,6,2,5,4,8,3,7};
//         int i=0;
//         int j=arr.length-1;
//         int maxarea = 0;
//         while(i<j){
//             int area=Math.min(arr[i],arr[j])*(j-i);
//             maxarea=Math.max(maxarea,area);
//             if(arr[i]<arr[j]){
//                 i++;
//             }
//             else{
//                 j--;
//             }
//         }
//          System.out.println(maxarea);
//     }
// }



                                              //Two Sum II
// import java.util.*;
// class TwoSumII{
//     public static void main(String[] args){
//         int [] arr={1,,3,4,7};
//         int t=8;
//         int i=0;
//         int j=arr.length-1;
//         while(i<j){
//             if((arr[i]+arr[j])==t){
//                 System.out.print(i+" "+j);
//                 break;
//             }
//             else if((arr[i]+arr[j])>t){
//                 j--;
//             }
//             else if((arr[i]+arr[j])<t){
//                 i++;
//             }
//         }
//     }
// }

                                       //Valid Palindrome
// import java.util.*;
// class ValidPalindrome {
//     public static void main(String[] args){
//         String s=",";
//         System.out.println(s);
//         String clean = s.replaceAll("[^a-zA-Z0-9]","");
//         System.out.println(clean);
//         int i=0;
//         boolean p=false;
//         int j=clean.length()-1;
//         while(i<=j){
//            if(clean.charAt(i)!=clean.charAt(j)){
//                System.out.print("Not Palindrome");
//                p=false;
//                break;
//            }
//             if(clean.charAt(i)==clean.charAt(j)){
//                  p=true;
//             }
        
//             i++;
//             j--;

//         }
//         if(p==true){
//         System.out.print("Palindrome");
//         }  
        
//     }
// }
                                    