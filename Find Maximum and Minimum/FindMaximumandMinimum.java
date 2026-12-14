
import java.util.*;

class MaxMin {

    void findMaxMin(int arr[]) {

        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {
                max = arr[i];
            }

            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = {10, 50, 20, 5, 40};

        MaxMin obj = new MaxMin();

        obj.findMaxMin(arr);

        sc.close();
    }
}
