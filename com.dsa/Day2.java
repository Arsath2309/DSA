
public class Day2 {

    public int secondLargestElement(int[] arr) {

        if (arr == null || arr.length < 2) {
            return -1;
        }

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        boolean maxFound = false;
        boolean secondMaxFound = false;

        for (int i = 0; i < arr.length; i++) {

            int current = arr[i];

            if (!maxFound) {
                max = current;
                maxFound = true;
            }
            else if (current > max) {
                secondMax = max;
                secondMaxFound = true;

                max = current;
            }
            else if (current < max &&  (!secondMaxFound || current > secondMax)) {
                secondMax = current;
                secondMaxFound = true;
            }
        }

        return secondMaxFound ? secondMax : -1;
    }

    public static void main(String[] args) {

        Day2 day2 = new Day2();

        int[] nums = {Integer.MIN_VALUE, -5, 10};

        int result = day2.secondLargestElement(nums);

        System.out.println("Result: " + result);
    }
}
