import java.util.*;
class HashSetBasich{
    public static void main(String[] args){
        HashSet<Integer> nums=new HashSet<>();
        nums.add(34);
        nums.add(87);
        nums.add(45);
        nums.add(43);
        nums.add(98);
        System.out.println(nums.size());
        System.out.println(nums.contains(43));
            nums.remove(98);

            System.out.print(nums);
    }
}