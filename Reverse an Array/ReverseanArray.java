
import java.util.*;

class ReverseArray {

    void reverse(int arr[]) {

        int start = 0;
        int end = arr.length - 1;

        while (start < end) {

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    void display(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = {10, 20, 30, 40, 50};

        ReverseArray obj = new ReverseArray();

        System.out.println("Original Array:");
        obj.display(arr);

        obj.reverse(arr);

        System.out.println("Reversed Array:");
        obj.display(arr);

        sc.close();
    }
}
