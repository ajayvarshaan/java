// public class Node {
//     int data;
//     Node next;

//     static Node head = null;

//     Node(int data) {
//         this.data = data;
//         this.next = null;
//     }

//     static void insertBeginning(int data) {
//         Node newNode = new Node(data);
//         newNode.next = head;
//         head = newNode;
//     }

//     static void display() {
//         Node temp = head;

//         while (temp != null) {
//             System.out.print(temp.data + " -> ");
//             temp = temp.next;
//         }

//         System.out.println("null");
//     }

//     public static void main(String[] args) {
//         insertBeginning(10);
//         insertBeginning(20);
//         insertBeginning(30);

//         display();
//     }
// }


// import java.util.*;

// public class Node{
//     int data;
//     Node next;

//     static Node head = null;

//     Node(int data){
//         this.data=data;
//         this.next=null;
//     }

//     static void insertBeginning(int data){
//         Node newNode = new Node(data);
//         newNode.next=head;
//         head=newNode;
//     }

//     static void dispaly(){
//         Node temp = head;

//         while(temp!=null){
//             System.out.print(temp.data + " -> ");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("enter number elements :");
//         int n = sc.nextInt();

//         for(int i=0;i<n;i++){
//             System.out.print("enter element :");
//             int valaue = sc.nextInt();

//             insertBeginning(valaue);
//         }
//         System.out.println("linked list is :");
//         dispaly();
//     }


// }


// public class Node {
//     int data;
//     Node next;

//     static Node head = null;

//     Node(int data) {
//         this.data = data;
//         this.next = null;
//     }

//     static void insertBeginning(int data) {
//         Node newNode = new Node(data);
//         newNode.next = head;
//         head = newNode;
//     }

//     static void insertEnd(int data){
//         if(head == null){
//             insertBeginning(data);
//         }

//         Node newNode= new Node(data);
//         Node temp = head;

//         while (temp.next != null) {
//             temp=temp.next;
            
//         }
//         temp.next = newNode;
//     }

//     static void display() {
//         Node temp = head;

//         while (temp != null) {
//             System.out.print(temp.data + " -> ");
//             temp = temp.next;
//         }

//         System.out.println("null");
//     }

//     public static void main(String[] args) {
//         insertBeginning(10);
//         insertBeginning(20);
//         insertBeginning(30);

//         insertEnd(40);

//         display();
//     }
// }



import java.util.*;

public class Node{
    int data;
    Node next;

    static Node head =null;

    Node(int data){
        this.data=data;
        this.next=null;
    }

    static void insertBeginning(int data){
        Node newNode = new Node(data);
        newNode.next=head;
        head=newNode;
    }

    static void insertEnd(int data){
        if(head==null){
            insertBeginning(data);
        }
        Node newNode = new Node( data);
        Node temp = head;

        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;

    }

    static void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " -> ");
            temp=temp.next;
        }
        System.out.println("null");


    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("enter number of elements :");
        int n = sc.nextInt();

        for(int i=0;i<n;i++){
            System.out.println("enter value :");
            int value = sc.nextInt();
            insertBeginning(value);
        }

        System.out.println("enter the element to insert at the end :");
        int m =sc.nextInt();

        for(int i=0;i<m;i++){
            System.out.println("enter the value");
            int value = sc.nextInt();
            insertEnd(value);
        }
        System.out.println("linked list is :");
        display();
    }
}