import java.util.*;
class ContainerWithMostWater{
    public static void main(String[] args){
        int[] arr={1,8,6,2,5,4,8,3,7};
        int i=0;
        int j=arr.length-1;
        int maxarea = 0;
        while(i<j){
            int area=Math.min(arr[i],arr[j])*(j-i);
            maxarea=Math.max(maxarea,area);
            if(arr[i]<arr[j]){
                i++;
            }
            else{
                j--;
            }
        }
         System.out.println(maxarea);
    }
}