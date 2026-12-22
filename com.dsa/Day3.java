import java.util.Arrays;
import java.util.HashMap;

public class Day3 {
    public int[] twoSum(int[] arr, int target){
        HashMap<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
           int diff = target - arr[i];
           if(seen.containsKey(diff)){
              return new int[]{seen.get(diff),i}; 
           }
            seen.put(arr[i], i);
        }

        return new int[]{};
    }
    
    public static void main(String[] args) {
        Day3 day3 = new Day3();
        int[] arr = {2,7,11,15};
        int target = 9;
       int[] result = day3.twoSum(arr, target);

        System.out.println("Result of Day 3 - Problem 1 : " + Arrays.toString(result));

    }
}
