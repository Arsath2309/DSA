import java.util.HashSet;

public class Day1 {
    public String longestSubstringWithoutRepeatingCharacters(String s){
        char[] arr = s.toCharArray();
        String longestSubString = "";
        int max = 0;
        for(int i=0; i<=arr.length-1; i++){
            for(int j=i; j<=arr.length-1; j++){
                if(uniqueElements(s, i, j)){
                    int currLength = j - i + 1;
                
                    if(currLength > max){
                        max = currLength;
                        longestSubString = s.substring(i, j+1);
                    }
                }
            }
        }

        return longestSubString;
    }

    public boolean uniqueElements (String s, int start, int end){
        HashSet<Character> set = new HashSet<>();
        char[] arr = s.substring(start,end+1).toCharArray();

        for (char c : arr) {
            if(set.contains(c)){
               return false;
            } 
            set.add(c);
        }
       
        return true;
    }

    public static void main(String[] args) {
        Day1 day1 = new Day1();
        String s = "impeccable";
        String result = day1.longestSubstringWithoutRepeatingCharacters(s);

        System.out.println("Result of Problem 1 ::: " + result);
    }
}