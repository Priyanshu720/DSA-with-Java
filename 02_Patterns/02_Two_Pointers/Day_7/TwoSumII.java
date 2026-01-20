import java.util.*;
class TwoSumII{
    public static void main(String[] args){
        int [] arr={1,,3,4,7};
        int t=8;
        int i=0;
        int j=arr.length-1;
        while(i<j){
            if((arr[i]+arr[j])==t){
                System.out.print(i+" "+j);
                break;
            }
            else if((arr[i]+arr[j])>t){
                j--;
            }
            else if((arr[i]+arr[j])<t){
                i++;
            }
        }
    }
}