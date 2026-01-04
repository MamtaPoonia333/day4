import java.util.*;
public class consective1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array (0s and 1s only):");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int maxCount = findMaxConsecutiveOnes(arr);
        System.out.println("The maximum number of consecutive 1s is: " + maxCount);
        sc.close();
    }

    public static int findMaxConsecutiveOnes(int[] nums) {
       int maxCount = 0;
       int zeroCount = 0;
       int left = 0;
       
       for (int right = 0; right < nums.length; right++) {
           if (nums[right] == 0) {
               zeroCount++;
           }
           
           // If we have more than one 0, shrink the window from left
           while (zeroCount > 1) {
               if (nums[left] == 0) {
                   zeroCount--;
               }
               left++;
           }
           
           // Current window size is the length of consecutive 1s with 1 swap allowed
           maxCount = Math.max(maxCount, right - left + 1);
       }
       
       return maxCount;
}
}