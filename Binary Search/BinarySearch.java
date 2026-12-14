
import java.util.*;

class BinarySearch {

    int search(int arr[], int target) {

        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            else if (arr[mid] < target) {
                start = mid + 1;
            }

            else {
                end = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50, 60, 70};

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter element to search:");
        int target = sc.nextInt();

        BinarySearch obj = new BinarySearch();

        int result = obj.search(arr, target);

        if (result == -1) {
            System.out.println("Element not found");
        } else {
            System.out.println("Element found at index " + result);
        }

        sc.close();
    }
}
