import java.util.*;
public class targetSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the target sum: ");
        int target = sc.nextInt();
       boolean count = countSubarraysWithSum(arr, target);
        System.out.println("The number of subarrays with sum " + target + " is: " + count);
        sc.close();
    }

    private static boolean countSubarraysWithSum(int[] arr, int target) {
        Set<Integer> prefixSums = new HashSet<>();
        int currentSum = 0;
        prefixSums.add(0); // To handle the case when subarray starts from index 0

        for (int num : arr) {
            currentSum += num;

            if (prefixSums.contains(currentSum - target)) {
                return true; // Found a subarray with the target sum
            }

            prefixSums.add(currentSum);
        }

        return false; // No subarray found with the target sum
    }
}
