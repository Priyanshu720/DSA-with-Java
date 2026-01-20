import java.util.*;
class DistinctElement{
    public static void main(String[] args){
        int [] arr={1,1,2,1};
        HashSet <Integer> nums=new HashSet<>();
        for(int i =0; i<arr.length; i++){
            nums.add(arr[i]);
        }
        System.out.println(nums);
    }
}