import java.util.Arrays;
import java.util.HashSet;

public class Day3 {
    public int[] twoSum(int[] arr, int target){
      for (int i = 0; i < arr.length; i++) {
        for (int j = i+1; j < arr.length; j++) {
          if(target == arr[i] + arr[j]){
            return new int[] {i,j};
          }
        }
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
