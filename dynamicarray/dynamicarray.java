
// class DynamicArray{
//     int [] arr;
//     int capacity;
//     int size;
//     DynamicArray(int capacity){
//         arr = new int[capacity];
//         this.capacity = capacity;
//         size=0;
//     }

//     boolean insert(int index , int element){
//                if(index <0  || index > size ){
//                 System.out.println("invalid index ");
//                 return false;
//                }
//                else if( size >= capacity){
//                 resize();
//                }
//                for(int i= size; i>index;i--){
//                 arr[i]=arr[i-1];
//                }
//             arr[index]=element;
//             size++;
//             return true;
//     }

//     int get(int index){
//         if(index <0 || index >= size){
//             System.out.println("invalid get index");

//         }
//         return arr[index];
//     }

//     void set(int index, int element){
//         if(index<0 || index>= size){
//             System.out.println("invalid set index");
//         }
//         arr[index]=element;
//     }

//     boolean delete(int index){
//         if(index <0 || index >= size){
//             System.out.println("invalid delete index");
//             return false;
//         }
//         for(int i=index;i<size-1;i++){
//             arr[i]=arr[i+1];
//         }
//         size--;
//         return true;
//     }

//     void display(){
//         for(int i=0;i<size;i++){
//             System.out.print(arr[i]+ " ");
//         }
//         System.out.println();
//     }

// int search(int element){
//     for(int i=0;i<size;i++){
//         if(arr[i]==element){
//             return i;
//         }
//     }
//     return -1;
// }

// void resize(){
//      capacity = 2*capacity;
//     int [] newarr = new int[capacity];
//     for(int i=0;i<size;i++){
//         newarr[i]=arr[i];  
//     }
//     arr=newarr;

// }

//     public static void main(String[] args){
//         DynamicArray arr1 = new DynamicArray(5);

//         arr1.insert(0, 5);
//         arr1.insert(1,4);
//         arr1.get(0);
//         arr1.set(2,78);
//         arr1.search(4);
//         arr1.delete(2);
//         arr1.display();
//     }
// }

import java.util.*;

class DynamicArray {
    int[] arr;
    int capacity;
    int size;

    DynamicArray(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        size = 0;
    }

    boolean insert(int index, int element) {
        if (index < 0 || index > size) {
            System.out.println("invalid index");
            return false;
        }else if(size >= capacity){
            resize();
        }

        for (int i = size; i > index; i--) {
            arr[i] = arr[i - 1];

        }
        arr[index] = element;
        size++;
        return true;
    }

    int get(int index) {
        if (index < 0 || index >= size) {
            System.out.println("invalid get index");
            return -1;
        }
        return arr[index];
    }

    boolean set(int index, int element) {
        if (index < 0 || index >= size) {
            System.out.println("invalid set index");
            return false;
        }
        arr[index] = element;
        return true;
    }

    int search(int element) {
        for (int i = 0; i < size; i++) {
            if (arr[i] == element) {
                return i;
            }
        }
        return -1;
    }

    boolean delete(int index) {
        if (index < 0 || index >= size) {
            System.out.println("invalid delete index");
            return false;
        }
        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        size--;
        return true;
    }

    void display() {
        for (int i = 0; i < size; i++) {
            System.out.println(arr[i] + " ");
        }
        System.out.println();
    }

    void resize(){
        capacity=capacity*2;
        int [] newarr = new int[capacity];
        for(int i=0;i<size;i++){
            newarr[i]=arr[i];
        }
        arr=newarr;
        System.out.println("Array resized to capacity : " + capacity);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the intial capacity of the array :");
        int capacity = sc.nextInt();

        DynamicArray arr1 = new DynamicArray(capacity);

        System.out.println("enter number of element to insert :");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("enter the index :");
            int index = sc.nextInt();
            System.out.println("enter the element :");
            int element = sc.nextInt();

            arr1.insert(index, element);

        }
        System.out.println("enter the array elements :");
        arr1.display();

        System.out.println("enter the index to get element :");
        int getIndex = sc.nextInt();
        System.out.println("element at index" + getIndex + "is:" +arr1.get(getIndex));

        System.out.println("enter the index to set element :");
        int setIndex = sc.nextInt();
        System.out.println("enter the new value :");
        int newValue = sc.nextInt();

        arr1.set(setIndex,newValue);

        System.out.println("enter the element to search :");
        int searchElement = sc.nextInt();
        int result = arr1.search(searchElement);

        if(result ==-1){
            System.out.println("invalid result search");
        }else{
            System.out.println("the element found at index : " + result);
        }

        System.out.println("enter the index to delete element : ");
        int d = sc.nextInt();

        arr1.delete(d);

        System.out.println("array after deletion");
        arr1.display();

        sc.close();
    }

}
