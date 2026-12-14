class RecursiveBinarySearch {

    int search(int arr[], int start, int end, int target) {

        if (start > end) {
            return -1;
        }

        int mid = start + (end - start) / 2;

        if (arr[mid] == target) {
            return mid;
        }

        if (arr[mid] < target) {
            return search(arr, mid + 1, end, target);
        }

        return search(arr, start, mid - 1, target);
    }

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};

        RecursiveBinarySearch obj =
            new RecursiveBinarySearch();

        System.out.println(
            obj.search(arr, 0, arr.length - 1, 40)
        );
    }
}