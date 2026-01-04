import java.util.*;

public class mergeSort {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number of elements: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter elements:");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}

		System.out.println("Original array: " + Arrays.toString(arr));
		mergeSort(arr, 0, arr.length - 1);
		System.out.println("Sorted array:   " + Arrays.toString(arr));
		sc.close();
	}

	// Merge sort recursively splits, then merges sorted halves
	private static void mergeSort(int[] arr, int left, int right) {
		if (left >= right) {
			return; // base case: single element
		}

		int mid = left + (right - left) / 2;
		mergeSort(arr, left, mid);      // sort left half
		mergeSort(arr, mid + 1, right); // sort right half
		merge(arr, left, mid, right);   // merge halves

		// Show progress after each merge step
		System.out.println("Merged " + left + "-" + right + ": " + Arrays.toString(arr));
	}

	private static void merge(int[] arr, int left, int mid, int right) {
		int n1 = mid - left + 1;
		int n2 = right - mid;

		int[] L = new int[n1];
		int[] R = new int[n2];

		for (int i = 0; i < n1; i++) {
			L[i] = arr[left + i];
		}
		for (int j = 0; j < n2; j++) {
			R[j] = arr[mid + 1 + j];
		}

		int i = 0, j = 0, k = left;
		while (i < n1 && j < n2) {
			if (L[i] <= R[j]) {
				arr[k++] = L[i++];
			} else {
				arr[k++] = R[j++];
			}
		}

		while (i < n1) {
			arr[k++] = L[i++];
		}
		while (j < n2) {
			arr[k++] = R[j++];
		}
	}
}
