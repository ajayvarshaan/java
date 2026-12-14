
class SelectionSort {

    void sort(int arr[]) {

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < n; j++) {

                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    public static void main(String[] args) {

        int arr[] = {50, 20, 40, 10, 30};

        SelectionSort obj = new SelectionSort();

        obj.sort(arr);

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}
