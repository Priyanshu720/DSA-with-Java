

                                         //TWO SUM

// import java.util.*;
// class TwoSum{
//    public static void main(String[] args){ 
//     int [] arr={2,11,7,13};
//     HashMap<Integer,Integer> nums=new HashMap<>();
//     int T=9;
//     for(int i=0; i<arr.length; i++){
//         int r=T-arr[i];
//               if(nums.containsKey(r)){             
//                 System.out.print(nums.get(r)+ " "+ i);
//               }
//               else{
//                 nums.put(arr[i],i);
//               }
//     }
// }}               



                                               //VALID ANAGRAM


// import java.util.*;
// class ValidAnagram{
//     public static void main(String[] args){
//         String s="silent";
//         String t="listen";
//         HashMap<Character,Integer> map=new HashMap<>();
//         for(int i =0; i<s.length(); i++){
//             char c=s.charAt(i);
//             map.put(c,map.getOrDefault(c,0)+1);
//             char ch=t.charAt(i);
//             map.put(ch,map.getOrDefault(ch,0)-1);
//         }
//         boolean k= false;
//         for(int count: map.values()){
//             if(count==0){
                
//                 k=true;}
//             }
//             if(k){
//                 System.out.print("true");
//             }
//              else{
//                   System.out.print("false");
//              }
        
    
    
// }}