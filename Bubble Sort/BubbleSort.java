
import java.util.*;

class BubbleSort {

    void sort(int arr[]) {

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    void display(int arr[]) {

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {

        int arr[] = {50, 20, 40, 10, 30};

        BubbleSort obj = new BubbleSort();

        obj.sort(arr);

        System.out.println("Sorted Array:");
        obj.display(arr);
    }
}
