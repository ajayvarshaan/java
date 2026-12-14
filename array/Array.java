

// class Array{
//     int [] arr;
//     int capacity;
//     int size;
//     Array(int capacity){
//         arr = new int[capacity];
//         this.capacity = capacity;
//         size=0;
//     }

//     boolean insert(int index , int element){
//                if(index <0 || size >= capacity || index > size ){
//                 System.out.println("invalid index ");
//                 return false;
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
// }

// int search(int element){
//     for(int i=0;i<size;i++){
//         if(arr[i]==element){
//             return i;
//         }
//     }
//     return -1;
// }


//     public static void main(String[] args){
//         Array arr1 = new Array(5);

//         arr1.insert(0, 5);
//         arr1.insert(1,4);
//         arr1.get(0);
//         arr1.set(2,78);
//         arr1.search(4);
//         arr1.delete(2);
//         arr1.display();
//     }
// }




// import java.util.*;
// class Array{
//     int [] arr;
//     int capacity;
//     int size;

//     Array(int capacity){
//         this.capacity=capacity;
//         arr = new int[capacity];
//         size=0;
//     }

//     boolean insert(int index, int element){
//         if(index <0 || size >= capacity || index >size){
//             System.out.println("invalid index");
//             return false;
//         }
//         for(int i=size;i>index;i--){
//             arr[i]=arr[i-1];
//         }
//         arr[index]=element;
//         size++;
//         return true;
//     }

//     void display(){
//         for(int i=0;i<size;i++){
//             System.out.println(arr[i] + " ");
//         }
//         System.out.println();
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         System.out.println("enter capacity of array");
//         int capacity = sc.nextInt();

//         Array arr1 = new Array(capacity);

//         System.out.println("enter no of element to insert");
//         int n = sc.nextInt();

//         for(int i=0;i<n;i++){
//             System.out.println("enter index");
//             int index = sc.nextInt();
//             System.out.println("enter element");
//             int element = sc.nextInt();

//             arr1.insert(index,element);
//         }
//         System.out.println("Array element");
//         arr1.display();

//         sc.close();


//     }



// }

// import java.util.*;
// class Array{
//     int arr[];
//     int capacity;
//     int size;

//     Array(int capacity){
//         this.capacity=capacity;
//        arr=new int[capacity];
//        size=0;
//     }

//     boolean insert(int index , int element){
//         if(index<0 || index > size || size >= capacity){
//             System.out.println("invalid index");
//             return false;
//         }

//         for(int i=size;i>index;i--){
//             arr[i]=arr[i-1];
//         }
//         arr[index]=element;
//         size++;
//         return true;
//     }

//     int get(int index){
//         if(index<0 ||index>=size){
//             System.out.println("invalid det index");
//             return -1;
//         }
//         return arr[index];
//     }

//     boolean set(int index, int element){
//         if(index <0 ||index>=size){
//             System.out.println("invalid set index");
//             return false;
//         }
//         arr[index]=element;
//         return true;
//     }

//     void display(){
//         for(int i=0;i<size;i++){
//             System.out.println(arr[i] + "");
//         }
//         System.out.println();
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         System.out.println("enter array capacity");
//         int capacity = sc.nextInt();

//         Array arr1 = new Array(capacity);

//         System.out.println("enter no of element to insert");
//         int n = sc.nextInt();

//         for(int i=0;i<n;i++){
//             System.out.println("enter the index");
//             int index = sc.nextInt();
//             System.out.println("enter the element");
//             int element = sc.nextInt();

//             arr1.insert(index, element);
//         }

//         System.out.println("array element");
//         arr1.display();

//         System.out.println("enter index to get element");
//         int getindex = sc.nextInt();

//         System.out.println("element at index " + getindex + "is" + arr1.get(getindex));

//         System.out.println("enter index to set element");
//         int setindex = sc.nextInt();

//         System.out.println("enter a new value to set");
//         int value = sc.nextInt();

//         arr1.set(setindex, value);

//         System.out.println("array element after set operation");
//         arr1.display();

//     }
// }



// import java.util.*;
// class Array{
//     int arr[];
//     int capacity;
//     int size;

//     Array(int capacity){
//         this.capacity=capacity;
//        arr=new int[capacity];
//        size=0;
//     }

//     boolean insert(int index , int element){
//         if(index<0 || index > size || size >= capacity){
//             System.out.println("invalid index");
//             return false;
//         }

//         for(int i=size;i>index;i--){
//             arr[i]=arr[i-1];
//         }
//         arr[index]=element;
//         size++;
//         return true;
//     }

//     int get(int index){
//         if(index<0 ||index>=size){
//             System.out.println("invalid det index");
//             return -1;
//         }
//         return arr[index];
//     }

//     boolean set(int index, int element){
//         if(index <0 ||index>=size){
//             System.out.println("invalid set index");
//             return false;
//         }
//         arr[index]=element;
//         return true;
//     }

//     int search(int element){
//         for(int i=0;i<size;i++){
//             if(arr[i]==element){
//                 return i;
//             }
//         }
//     return -1;
//     }

//     void display(){
//         for(int i=0;i<size;i++){
//             System.out.println(arr[i] + "");
//         }
//         System.out.println();
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         System.out.println("enter array capacity");
//         int capacity = sc.nextInt();

//         Array arr1 = new Array(capacity);

//         System.out.println("enter no of element to insert");
//         int n = sc.nextInt();

//         for(int i=0;i<n;i++){
//             System.out.println("enter the index");
//             int index = sc.nextInt();
//             System.out.println("enter the element");
//             int element = sc.nextInt();

//             arr1.insert(index, element);
//         }

//         System.out.println("array element");
//         arr1.display();

//         System.out.println("enter index to get element");
//         int getindex = sc.nextInt();

//         System.out.println("element at index " + getindex + "is" + arr1.get(getindex));

//         System.out.println("enter index to set element");
//         int setindex = sc.nextInt();

//         System.out.println("enter a new value to set");
//         int value = sc.nextInt();

//         arr1.set(setindex, value);

//         System.out.println("array element after set operation");
//         arr1.display();

//         System.out.println("enter the element to search");
//         int searhElement = sc.nextInt();

//         int result = arr1.search(searhElement);
//         if(result == -1)
//             System.out.println("element not found in array");
//         else
//             System.out.println("element found at index " + result);

//     }
// }





import java.util.*;
class Array{
    int arr[];
    int capacity;
    int size;

    Array(int capacity){
        this.capacity=capacity;
       arr=new int[capacity];
       size=0;
    }

    boolean insert(int index , int element){
        if(index<0 || index > size || size >= capacity){
            System.out.println("invalid index");
            return false;
        }

        for(int i=size;i>index;i--){
            arr[i]=arr[i-1];
        }
        arr[index]=element;
        size++;
        return true;
    }

    int get(int index){
        if(index<0 ||index>=size){
            System.out.println("invalid det index");
            return -1;
        }
        return arr[index];
    }

    boolean set(int index, int element){
        if(index <0 ||index>=size){
            System.out.println("invalid set index");
            return false;
        }
        arr[index]=element;
        return true;
    }

    int search(int element){
        for(int i=0;i<size;i++){
            if(arr[i]==element){
                return i;
            }
        }
    return -1;
    }

    boolean delete(int index){
        if(index <0 || index >= size){
            System.out.println("invalid delete index");
            return false;
        }
        for(int i=index;i<size-1;i++){
            arr[i]=arr[i+1];
        }
        size--;
        return true;
    }

    void display(){
        for(int i=0;i<size;i++){
            System.out.println(arr[i] + "");
        }
        System.out.println();
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("enter array capacity");
        int capacity = sc.nextInt();

        Array arr1 = new Array(capacity);

        System.out.println("enter no of element to insert");
        int n = sc.nextInt();

        for(int i=0;i<n;i++){
            System.out.println("enter the index");
            int index = sc.nextInt();
            System.out.println("enter the element");
            int element = sc.nextInt();

            arr1.insert(index, element);
        }

        System.out.println("array element");
        arr1.display();

        System.out.println("enter index to get element");
        int getindex = sc.nextInt();

        System.out.println("element at index " + getindex + "is" + arr1.get(getindex));

        System.out.println("enter index to set element");
        int setindex = sc.nextInt();

        System.out.println("enter a new value to set");
        int value = sc.nextInt();

        arr1.set(setindex, value);

        System.out.println("array element after set operation");
        arr1.display();

        System.out.println("enter the element to search");
        int searhElement = sc.nextInt();

        int result = arr1.search(searhElement);
        if(result == -1)
            System.out.println("element not found in array");
        else
            System.out.println("element found at index " + result);

        System.out.println("enter index to delete element");
        int deleteIndex = sc.nextInt();

        arr1.delete(deleteIndex);
        
        System.out.println("array element after delete operation");
        arr1.display();

        sc.close();

    }
}