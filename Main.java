// class Demo{
//     public static void main(String[] args) {
//         System.out.println("Hello, World!");
//     }
// }

// public class demo{
//     public static void main(String[] args){

//         boolean rain = true;
//         if(rain){
//             System.out.println("take an umberrala");
//         }
//         else{
//             System.out.println("enjoy the sunlight");
//         }
//     }
// }

// class demo{
//     public static void main(String[] args){
//         if(5>4){
//             System.out.println("5 is greater than 4");
//         }else{
//             System.out.println("4 is greater than 5");
//         }
//     }
// }

// class demo {
//     public static void main(String[] args){
//        int n = 40;
//         int n2=50;

//         if(n >= n2){
//             System.out.println("n is greater ");
//         }else{
//             System.out.println("n2 is greater ");
//         }
//     }
// }

// import java.util.Scanner;
// class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int num1 = sc.nextInt();
//         int num2 = sc.nextInt();

//         if(num1==num2){
//             System.out.println("Both are equal");
//         }else{
//             System.out.println("Both are not equal");
//         }

//     }
// }

//comaparing strings

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         String f1 = "apple";
//         String f2 = "apple";

//         String a1= new String("orange");
//         String a2 = new String("orange");

//         System.out.println(f1==f2);
//         System.out.println(a1.equals(a2));
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         String a = "one";
//         String b= "one";
//         String c=b;
//         System.out.println(a==c);
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         String a = "one";
//         String b= new String("one");
//         String c=b;
//         System.out.println(a.equals(c));
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         String RCB = sc.nextLine();

//         if(RCB.equals("win")){
//             System.out.println("Ee sala cup namde");
//         }else{
//             System.out.println("Cup illa");
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         String meghana = sc.nextLine();

//         if(meghana.equals("dead")){
//             System.out.println("RIP Meghana");
//         }else{
//             System.out.println("Surya weds meghana");
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){

//         Scanner sc = new Scanner(System.in);

//         int marks = sc.nextInt();
//         if(marks >= 35){
//             System.out.println("pass");
//         }else{
//             System.out.println("fail");
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){

//         Scanner sc = new Scanner(System.in);

//         int income = sc.nextInt();
//         if(income >= 7000){
//             System.out.println("Scholrship granted");
//         }else{
//             System.out.println("No scholarship");
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){

//         Scanner sc = new Scanner(System.in);

//         int num= sc.nextInt();
//         if(num %3==0 && num %5==0){
//             System.out.println("divisable by 3 and 5");
//         }else{
//             System.out.println("not divisable by 3 and 5");
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         boolean cricket = sc.nextBoolean();
//         boolean football = sc.nextBoolean();

//         if(cricket || football){
//             System.out.println("you are a sports person");
//     }else{
//             System.out.println("you are not a sports person");
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int num = sc.nextInt();

//         if(num%2 == 0){
//             System.out.println("it is an even number");
//         }else{
//             System.out.println("it is an odd number");
//         }

//     }
// }

// else if and nested if

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int score = sc.nextInt();

//         if(score >90){
//             System.out.println("macbook pro");
//         }else if(score > 60){
//             System.out.println("iphone");
//         }else if(score > 35){
//             System.out.println("video game");
//         }else{
//             System.out.println("nothing");
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         boolean kfc = sc.nextBoolean();
//         boolean chicken = sc.nextBoolean();
//         boolean pepsi = sc.nextBoolean();

//         if(kfc){
//             System.out.println("enter into kfc");

//             if(chicken){
//                 System.out.println("eat chicken");

//                 if(pepsi){
//                     System.out.println("drinking pepsi");
//                 }
//             }
//         }
//     }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int score = sc.nextInt();

//         if(score>=70){
//             System.out.println("Exccellent");
//         }else if(score>=50 ){
//             System.out.println("Good");
//         }else{
//             System.out.println("need to improve");
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int c = sc.nextInt();
//         int d = sc.nextInt();
//         int e = sc.nextInt();
//         int sum = a+b+c+d+e;
//         int avg = sum/5;

//         if(avg <=35){
//             System.out.println("additional study required");
//         }else{
//             System.out.println("good to go");
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){

//         Scanner sc = new Scanner(System.in);

//         String light1 = sc.nextLine();

//         if(light1.equals("red")){
//             System.out.println("stop");

//         }else if(light1.equals("yellow")){
//             System.out.println("get ready");
//         }else if(light1.equals("green")){
//             System.out.println("go");
//         }else{
//             System.out.println("invalid input");
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){

//         Scanner sc =new Scanner(System.in);

//         System.out.println("Enter the salary");
//         int salary = sc.nextInt();
//         System.out.println("Enter the age");
//         int age = sc.nextInt();

//         if(salary>=20000 || age <=25){
//             System.out.println("You are eligible for loan");
//             System.out.println("Enter the loan amount");
//             int loan = sc.nextInt();

//             if(loan <= 50000){
//                 System.out.println("Your loan is approved");
//             }else{
//                 System.out.println("Max amount is 50000");
//             }

//         }else{
//             System.out.println("You are not eligible for loan");
//         }
//     }
// }

// ternary operator

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         boolean rain = sc.nextBoolean();

//         String result = rain ? "take an umbrella" : "enjoy the sunlight";
//         System.out.println(result);
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int num1 = sc.nextInt();
//         int num2 = sc.nextInt();

//         int max = (num1 > num2) ? num1 : num2;
//         System.out.println(max);

//     }
// }

// for loops :

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();

//         for(int i=1;i<=n;i++){
//             System.out.println(i);
//         }

//         }
//     }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//          String name = sc.nextLine();

//          for(int i=0;i<=name.length();i++){
//             System.out.println(name.charAt(i) );

//          }

//         }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int a = sc.nextInt();
//         int b= sc.nextInt();

//         for(int i=a;i<=b;i++){
//             System.out.println(i);
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int countEven = 0;
//        int countOdd =0;
//        int n = sc.nextInt();
//        for(int i=1;i<=n;i++){

//         if(i%2==0){
//             countEven = countEven+1;
//             System.out.println("even number : " +i);
//             System.out.println("count of even numbers: " + countEven);
//         }else{
//              countOdd = countOdd +1;
//             System.out.println("odd number : " +i);
//             System.out.println("count of odd numbers: " + countOdd);
//         }
//        }
//        System.out.println("total even number:" + countEven);
//        System.out.println("total odd number:" + countOdd);

//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int sum =0;
//         int n = sc.nextInt();
//         for(int i=1;i<=n;i++){
//             if(i%3==0 && i%5==0){
//                 System.out.println("number is divisible by 3 and 5:" + i);
//                 sum=sum+1;
//                System.out.println("sum of numbers divisible by 3 and 5: " + sum);
//             }
//         }
//         System.out.println(sum);
//     }
// }

// arrays

// import java.util.*;
// public class demo{  
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//     System.out.println("Enter the size of the array");
//         int n = sc.nextInt();

//         int[] arr = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         System.out.println("Array elements are:");

//         for(int i=0;i<n;i++){
//             System.out.println(arr[i]);
//         }

//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the size of the array");
//         int n= sc.nextInt();
//         int [] arr = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int count = 0;
//         int sum =0;
//         for(int i=0;i<n;i++){
//             System.out.println(arr[i]);
//             count = count +1;
//             sum = sum +arr[i];
//         }
//         System.out.println("total count:" + count);
//         System.out.println("total sum:" + sum);

//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the size of the array");
//         int marks = sc.nextInt();
//         int [] arr = new int[marks];

//         for(int i=0;i<marks;i++){
//             arr[i]=sc.nextInt();
//         }

//         int count = 0;
//         int sum=0;

//         for(int i=0;i<marks;i++){
//             // System.out.println(arr[i]);
//             count=count+1;
//             sum=sum+arr[i];
//         }
//         System.out.println("total count:" + count);
//         System.out.println("total sum:" + sum);
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the size of the array");
//         int n= sc.nextInt();

//         int [] arr =new int[n];

//         for(int i=0;i<n;i++){
//             arr[i] =sc.nextInt();
//         }

//         int count =0;
//         int sum =0;

//         for(int i=0;i<n;i++){
//             System.out.println(arr[i]);
//             count=count+1;
//             sum=sum+arr[i];
//         }
//         System.out.println("total count:" + count);
//         System.out.println("total sum:" + sum);
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the size of the array");
//         int n = sc.nextInt();

//         int arr[] = new int[n];

//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }

//         int mid = n/2;

//         System.out.println(arr[mid]);
//     }
// }

// nested loop:

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         for(int i=0;i<=5;i++){
//             System.out.println("Ajay");
//             for(int j=0;j<=2;j++){
//                 System.out.println(" Varshaan");
//             }
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){

//         for(int i=0;i<3;i++){
//             for(int j=0;j<3;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         for(int i=0;i<=3;i++){
//             for(int j=0;j<i;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }

//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n=sc.nextInt();
//         for(int i=0;i<=n;i++){
//            for(int j=0;j<i;j++){
//             System.out.print("*");
//            }
//            System.out.println();
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         System.out.println("enter the rows");
//         int r = sc.nextInt();
//         System.out.println("enter the columns");
//         int c = sc. nextInt();

//         int[][] arr = new int[r][c];

//         System.out.println("enter matrix element");

//         for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//                 arr[i][j] = sc.nextInt();
//             }
//         }
//         System.out.println("matrix elements are:");

//         for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//                 System.out.print(arr[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }
// }

// while loop :

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//          Random rand = new Random();

//          int newnum = 0;

//          while(newnum!=5){
//             newnum = rand.nextInt(11);
//             System.out.println(newnum);
//          }

//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         int count = 1;

//         do{
//            System.out.println("ajay"); 
//            count =count+1;
//         }while(count<=2);
//     }
// }

// import java.util.*;

// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//        int count =0;

//         do{
//             count = sc.nextInt();
//         }while(count>=10);
//     }
// }

// classes and objects 

// public class demo{
//     int coffee =20;
//     int tea =  15;

//     public static void main(String[] args){

//         demo server = new demo();
//         System.out.println(server.coffee);

//         demo server2 = new demo();
//         System.out.println(server2.tea) ;

//     }
// }

// public class demo{
//     String name="";
//     String processor = "";
//     int ram = 0;
//     int price = 0;

//     public static void main(String[] args){
//         demo lap1 =new demo();
//         lap1.name = "Dell";
//         lap1.processor = "i7";  
//         lap1.ram = 16;
//         lap1.price = 70000;

//         System.out.println(lap1.name + " " + lap1.processor + " " + lap1.ram + " GB RAM " + lap1.price);
//     }

// }

//  public class demo{

//   String name;
//   int age;

//   public static void main(String[] args){
//       demo student = new demo();

//       student.name = "Ajay";
//       student.age = 21;

//       System.out.println("Name: " + student.name);
//       System.out.println("Age: " + student.age);
//   }
//  }

// import java.util.*;
//  public class demo{
//     String name;
//     int age;

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//           System.out.println("enter number of students");

//         int n = sc.nextInt();

//         demo[] student = new demo[n];

//         for(int i=0;i<n;i++){
//             student[i] = new demo();

//             System.out.println("enter the name of the student");
//             student[i].name = sc.next();

//             System.out.println("enter the age of the student");
//             student[i].age = sc.nextInt();

//         }
//         System.out.println("student details are:");
//         for(int i=0;i<n;i++){
//             System.out.println(student[i].name + " " + student[i].age);
//         }
//     }
//  }

//functions 

// public class demo{
//     void greetings(){
//         System.out.println("Hello, welcome to Java programming!");
//     }

//     void add(int a, int b){
//         int sum = a+b;
//         System.out.println(sum);
//     }

//     public static void main(String[] args){
//         demo obj = new demo();
//         obj.greetings();
//         obj.add(5,2);

//     }
// }

// public class demo{
//    static void iphone(){
//         System.out.println("iphone 14 pro max");
//     }

//     static void samsung(){
//         System.out.println("samsung galaxy s23 ultra");
//     }

//     static void nothing(){
//         System.out.println("nothing 3");
//     }

//     public static void main(String[] args){
//               iphone();
//               samsung();
//               nothing();
//     }
// }

// public class demo{

//     static int a = 10;
//     static int b= 20;

//     static void add(){
//         System.out.println(a+b);
//     }
//     public static void main(String[] args){
//          add();
//     }
// }

// public class demo{
//     static int appple_price = 20;
//     static int apple_count = 5;

//     static void total_money(){
//         System.out.println(apple_count*appple_price);
//     }
//     public static void main(String[] args){
//              total_money();
//     }
// }

// import java.util.Scanner;

// public class demo {
//     static void getsoap(int money_soap) {
//         if (money_soap >= 20) {
//             System.out.println("you can get soap");
//         } else {
//             System.out.println("you cannot get soap");
//         }
//     }

//     static void getchocolate(int money_chocolate) {
//         if (money_chocolate >= 10) {
//             System.out.println("you can get chocolate");
//         } else {
//             System.out.println("you cannot get chocolate");
//         }
//     }

//     static void getboth(int money_soap, int money_chocolate) {
//         if (money_soap >= 20 && money_chocolate >= 10) {
//             System.out.println("you can get both soap and chocolate");
//         } else {
//             System.out.println("you cannot get both soap and chocolate");
//         }
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter the amount of money you have for soap ");
//         int money_soap = sc.nextInt();
//         System.out.println("enter the amount of money you have for chocolate");
//         int money_chocolate = sc.nextInt();
//         System.out.println(
//                 "You have " + money_soap + " rupees for soap and " + money_chocolate + " rupees for chocolate.");
//         getsoap(money_soap);
//         getchocolate(money_chocolate);
//         getboth(money_soap, money_chocolate);
//     }
// }

// import java.util.*;

// public class demo{

//     static void add(int num1 , int num2){
//         int sum = num1+num2;
//         System.out.println((sum));
//     }
//     public static void main(String[] args){
//              Scanner sc = new Scanner(System.in);

//              System.out.println("enter the first number");
//              int num1 = sc.nextInt();
//              System.out.println("enter the second number");
//              int num2 = sc.nextInt();
//              System.out.println("the sum of " + num1 + " and " + num2 + " is: ");
//             add(num1,num2);
//     }
// }

// return keyword : is used to exit a method and optionally return a value from the method to the caller. 
// It is used to specify the value that a method should return after it has completed its execution.
// When a return statement is encountered, the method terminates and control is passed back to the caller, along with any specified return value.

// public class demo{
//     static int sum(int a, int b){
//         int result = a+b;
//         return result;
//     }
//     public static void main(String[] args){
//         int sum =  sum(5,10);
//         System.out.println(sum);
//     }
// }

// public class demo{

//     static String getName(){
//         return "ajay";
//     }
//     public static void main(String[] args){
//         String name = getName();
//         System.out.println(name);

//     }
// }

// import java.util.*;
// public class demo{
//     static void evenorodd(int num){
//         if(num%2==0){
//             System.out.println(num + " is an even number");
//         }else{
//             System.out.println(num + " is an odd number");
//         }
//     }
//     public static void main(String[] args){
//          Scanner sc = new Scanner(System.in);
//          System.out.println("enter the number");
//          int num = sc.nextInt();
//          evenorodd(num);

//     }
// }

// import java.util.*;

// public class demo {
//     static String passorfail(int score) {
//         if (score >= 35) {
//             return "pass";
//         } else {
//             return "fail";
//         }
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter the mark");
//         int total = sc.nextInt();
//         String result = passorfail(total);
//         System.out.println(result);

//     }
// }

//method overloading 

// import java.util.*;
// public class demo{

//      static int display(int a, int b){
//         System.out.println("adding two int");
//         return a+b;
//     }

//     static int display(int a,int b,int c){
//         System.out.println("adding three int");
//         return a+b+c;
//     }

//     public static void main(String[] args){
//          Scanner sc = new Scanner(System.in);

//          System.out.println("enter two values");
//           int x= sc.nextInt();
//           int y =sc.nextInt();
//           int result1 = display(x,y);
//           System.out.println(result1);

//           System.out.println("enter three values");
//           int a = sc.nextInt();
//           int b= sc.nextInt();
//           int c= sc.nextInt();

//           int result2 = display(a, b, c);
//           System.out.println(result2);
//     }
// }

// public class demo{

//     static void sum(int a,int b){
//         System.out.println(a+b);
//     }
//     static void sum(int a, int b, int c){
//         System.out.println(a+b+c);
//     }
//     public static void main(String[] args){
//                sum(2,5);
//                sum(1,2,3);
//     }
// }

// import java.util.*;

// public class demo {
//     static int total(int a, int b) {
//         System.out.println(" two subject mark");
//         return a + b;
//     }

//     static int total(int a, int b, int c) {
//         System.out.println(" three subject mark");
//         return a + b + c;
//     }

//     static double total(double a, double b) {
//         System.out.println(" decimal mark");
//         return a + b;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter the two subject mark");
//         int x = sc.nextInt();
//         int y = sc.nextInt();
//         int result1 = total(x, y);
//         System.out.println(result1);
//         System.out.println("enter three subject mark");
//         int c = sc.nextInt();
//         int d = sc.nextInt();
//         int e = sc.nextInt();

//         int result2 = total(d, e, c);
//         System.out.println(result2);

//         System.out.println("enter the decimal mark");
//         double t = sc.nextDouble();
//         double h = sc.nextDouble();

//         double result3 = total(t, h);
//         System.out.println(result3);

//     }
// }

// for each 

// public class demo{
//     public static void main(String[] arg){
//         int [] arr ={1,2,3,4,5};

//         for(int var : arr){
//             System.out.println(var);
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();

//         int[] arr = new int[n];

//         System.out.println("enter the numbers");

//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         System.out.println("number are");
//         for(int var:arr){
//             System.out.println(var);
//         }

//     }
// }

// import java.util.*;

// public class demo{

//     String name;
//     int marks;

//     public static void main(String[] args){
//     Scanner sc = new Scanner(System.in);

//     System.out.println("enter the number of students");
//     int n = sc. nextInt();

//     demo[]student = new demo[n];

//     for(int i=0;i<n;i++){
//         student[i] = new demo();

//         System.out.println("enter the student name");
//         student[i].name = sc.next();

//         System.out.println("enter marks");
//         student[i].marks = sc.nextInt();
//     }

//     int total =0;

//     for(demo stu:student){
//         total=total+stu.marks;
//     }

//     System.out.println("total marks :" + total );

//     System.out.println("Student details");

//     for(demo stu:student){
//         System.out.println(stu.name + " " + stu.marks);
//     }

// }

// }

// import java.util.*;
// public class demo{
//     String name;
//     int price;

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         System.out.println("enter the number of products");
//         int n = sc. nextInt();

//         demo[] product = new demo[n];

//         for(int i=0;i<n;i++){
//             product[i] = new demo();

//            System.out.println("Enter the product name");
//             product[i].name = sc.next();
//           System.out.println("enter the product price");
//             product[i].price = sc.nextInt();
//         }
//         int total = 0;
//         for(demo var : product){
//             total = total + var.price;
//         }

//         System.out.println("total price : " + total );

//         System.out.println("enter the full detials : ");
//         for(demo var : product){
//             System.out.println(var.name + " " + var.price);
//         }
//     }
// }

// constructor 

// public class demo{
//     int marks;
//     String name;

//     demo(){
//         System.out.println("hello");
//     }

//     public static void main(String[] args){
//         demo ob1 = new demo();
//         System.out.println(ob1.marks);
//     }
// }

// import java.util.*;

// public class demo{

//     String name;
//     int age ;
//     int marks;

//     demo(String n,int a, int m){
//         name = n;
//         age = a;
//         marks = m;
//     }

//     public static void main(String[] args){

//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter the number of students");
//         int n = sc.nextInt();

//         demo[] students = new demo[n];

//         for(int i=0;i<n;i++){

//             System.out.println("enter name");
//             String name = sc.next();
//             System.out.println("enter age");
//             int age = sc.nextInt();
//             System.out.println("enter marks");
//             int marks = sc.nextInt();

//             students[i] = new demo(name, age, marks);
//         }

//         int total =0;

//         for(demo var : students){
//             total = total + var.marks;
//         }
//         System.out.println("total marks : " +" "+ total);

//         System.out.println("enter the full detail");
//             for(demo var : students){
//                 System.out.println(var.name + " " + var.age+ " "+ var.marks);

//         }
//     }
// }

// import java.util.*;

// public class demo{
//     String name;
//     int age;
//     int marks;

//     demo(String n, int a, int m){
//           name = n;
//           age =a;
//           marks =m;
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();

//         demo[] students = new demo[num];
//         for(int i=0;i<num;i++){
//             System.out.println("Enter student name :");
//             String name = sc.next();
//             System.out.println("Enter student age :");
//             int age = sc.nextInt();
//             System.out.println("Enter student mark : ");
//             int marks = sc.nextInt();

//             students[i] = new demo(name,age,marks);

//         }

//         int total = 0;
//         for(demo var : students){
//             total= total + var.marks;
//         }
//         System.out.println("total marks :" + total);
//          System.out.println("Enter full details : ");
//         for(demo var : students){
//             System.out.println(var.name + " "+ "where age is" +" "+ var.age+" "+ "and secured "+" "+var.marks);

//         }

//     }
// }

// import java.util.*;

// public class demo{
//     String name;
//     int number;
//     double balance;

//     demo(String n , int num , double b){
//         name  = n ;
//         number = num;
//         balance =b;
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter number of customers");
//         int n = sc.nextInt();

//         demo[] account = new demo[n];

//         for(int i=0;i<n;i++){
//             System.out.println("enter the name : ");
//             String name = sc.next();
//             System.out.println("enter account number :");
//             int number = sc.nextInt();
//             System.out.println("enter the balance :");
//             double balance = sc.nextDouble();

//             account[i] = new demo(name, number, balance);

//         }

//         double totalbalance = 0;

//         for(demo var : account){
//             totalbalance = totalbalance + var.balance;
//         }

//         System.out.println("total balance :" + totalbalance );

//         System.out.println("full details : ");

//         for(demo var : account){
//             System.out.println(var.name + " " + var.number +" "+ var.balance);
//         }
//     }
// }

// import java.util.*;
// public class demo{
//     int id;
//     String name;
//     double salary;

//     demo(int id,String name,double salary){
//           this.name = name;
//           this.id =id;
//           this.salary=salary;
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter number persons : ");
//         int n = sc.nextInt();

//         demo[] persons = new demo[n];

//         for(int i=0;i<n;i++){
//             System.out.println("enter the person id :");
//             int id = sc.nextInt();
//             System.out.println("enter the person name :");
//             String name = sc.next();
//             System.out.println("enter the person salary");
//             double salary = sc.nextDouble();

//             persons[i] = new demo(id, name, salary);
//         }

//         double totalsalary = 0;
//         for(demo var:persons){
//             totalsalary =totalsalary+var.salary;
//         }
//         System.out.println("total salary :" + totalsalary);

//         System.out.println("enter the overall details");
//         for(demo var:persons){
//             System.out.println("the person whose id " + " "+var.id +" "+"and whose name is"+" "+var.name+",got the salary of"+" "+var.salary);
//         }
//     }
// }

//inheritance 

// class Animal{
//     void eat(){
//         System.out.println("eat");
//     }
// }

// class dog extends Animal{
//     void bark(){
//         System.out.println("bark");
//     }
// }

// public class demo{
//     public static void main(String[] args){
//         dog d1 =new dog();
//         d1.eat();
//         d1.bark();
//     }
// }

// import java.util.*;

// class Person{
//     String name;
//     int age;

//     Person(String name, int age){
//         this.name=name;
//         this.age=age;

//     }
//     void displayPerson(){
//         System.out.println("name :"  +name);
//         System.out.println("age :" + age);
//     }
// }

// class Employee extends Person{
//     int empid;
//     double salary;

//     Employee(String name,int age,int empid,double salary){
//         super(name,age);
//         this.empid=empid;
//         this.salary=salary;
//     }

//     void displayemployee(){
//         displayPerson();
//         System.out.println("enter empid :" + empid);
//         System.out.println("salary :" + salary);
//     }
// }

// class Manager extends Employee{
//     String department;

//     Manager(String name,int age,int empid,double salary,String department){
//          super(name, age, empid, salary);
//          this.department=department;
//     }

//     void displayManger(){
//         displayemployee();
//         System.out.println("department :" + department);
//     }
// }

// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter total numbers");
//         int n = sc. nextInt();

//         Manager[] emp = new Manager[n];

//         for(int i=0;i<n;i++){
//             System.out.println("enter name");
//             String name = sc.next();
//             System.out.println("enter age");
//             int age = sc.nextInt();
//             System.out.println("enter empid :");
//             int empid = sc.nextInt();
//             System.out.println("enter salary :");
//             double salary = sc.nextDouble();
//             System.out.println("enter department :");
//             String department = sc.next();

//             emp[i] = new Manager(name,age,empid,salary,department);
//         }
//         System.out.println("enter full details");

//         for(Manager var: emp){
//              System.out.println("-------------");
//             var.displayManger();
//              System.out.println("-------------");
//         }

//         sc.close();
//     }
// }

// import java.util.*;

// class Animal{
//     String name;
//     int age;

//     void makeSound(){
//         System.out.println("Animal make sound");
//     }
// }

// class Dog extends Animal{
//     String breed;

//     @Override
//     void makeSound(){
//         System.out.println("dog barks");
//     }

//     void fetch(){
//         System.out.println("dog is fetching");
//     }

// }

// class Cat extends Animal{
//       String color;

//       @Override
//       void makeSound(){
//         System.out.println("meow...");
//       }

//       void climb(){
//         System.out.println("cat climb");
//       }
// }

// public class demo{
//     public static void main(String[] args){
//         Dog d1 =new Dog();
//         d1.name = "tia";
//         d1.makeSound();

//         Cat c1 =new Cat();
//         c1.name="pinky";
//         c1.makeSound();
//     }
// }

// import java.util.*;

// class Vehicle {
//     String brand;
//     int year;

//     Vehicle(String brand, int year){
//          this.brand=brand;
//          this.year = year;
//     }

//     void startEngine(){
//         System.out.println("vehicle engine starts");
//     }

//     void displayVehicle(){
//         System.out.println("brand :" + brand);
//         System.out.println("year : " + year);
//     }
// }

// class Car extends Vehicle{
//     String fuelType;

//     Car(String brand, int year,String fuelType){
//           super(brand,year);
//           this.fuelType=fuelType;
//     }
//     @Override
//      void startEngine(){
//         System.out.println("Car  engine starts");
//     }

//     void drive(){
//         System.out.println("car is driving");
//     }

//     void displayCar(){
//         System.out.println("furltype : " + fuelType);
//     }
// }

// class Truck extends Vehicle{
//     int loadCapacity;

//     Truck(String brand, int year, int loadCapacity){
//         super(brand, year);
//         this.loadCapacity=loadCapacity;

//     }

//      @Override
//      void startEngine(){
//         System.out.println("truck  engine starts");
//     }

//     void haul(){
//         System.out.println("truck is driving");
//     }

//     void displaytruck(){
//         System.out.println("loadCapacity :" + loadCapacity);
//     }

// }

// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter the total vehicles");
//         int n = sc. nextInt();

//         Car[] c1 = new Car[n];
//         for(int i=0;i<n;i++){
//             System.out.println("enter car brand");
//             String brand = sc.next();
//             System.out.println("enter year");
//             int year = sc.nextInt();
//             System.out.println("enter fueltype");
//             String fuelType = sc.next();

//             c1[i] = new Car(brand, year, fuelType) ;

//         }

//         Truck[] t1 = new Truck[n];
//              for(int i=0;i<n;i++){
//             System.out.println("enter Truck brand");
//             String brand = sc.next();
//             System.out.println("enter year");
//             int year = sc.nextInt();
//             System.out.println("enter loadCapacity");
//             int loadCapacity = sc.nextInt();

//             t1[i] = new Truck(brand, year, loadCapacity) ;

//         }

//         System.out.println("enter car detail");
//         for(Car var : c1){
//             System.out.println(var.brand + var. year);
//             var.displayCar();
//         }
//         System.out.println("enter truck details");
//         for(Truck var:t1){
//               System.out.println(var.brand + var. year);
//             var.displaytruck();
//         }
//     }
// }

// import java.util.*;

// abstract class Employee {
//     String name;
//     int id;

//     Employee(String name, int id) {
//         this.name = name;
//         this.id = id;
//     }

//     abstract double calculateSalary();

//     void displayEmployee() {
//         System.out.println("name :" + name);
//         System.out.println("id :" + id);
//     }
// }

// class Fulltime extends Employee {

//     double monthlySalary;

//     Fulltime(String name, int id, double monthlySalary) {
//         super(name, id);
//         this.monthlySalary = monthlySalary;
//     }

//     @Override
//     double calculateSalary() {
//         return monthlySalary;
//     }
// }

// class PartTime extends Employee {
//     int hoursworked;
//     double rateperhour;

//     PartTime(String name, int id, int hoursworked, double rateperhour) {
//         super(name, id);
//         this.hoursworked = hoursworked;
//         this.rateperhour = rateperhour;
//     }

//     @Override
//     double calculateSalary() {
//         return hoursworked * rateperhour;
//     }
// }

// public class demo {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter no of emp");
//         int n = sc.nextInt();

//         Employee[] emp = new Employee[n];

//         for (int i = 0; i < n; i++) {
//             System.out.println("enter the emp type :");
//             int choise = sc.nextInt();

//             System.out.println("enter name :");
//             String name = sc.next();
//             System.out.println("enter the id :");
//             int id = sc.nextInt();

//             if (choise == 1) {
//                 System.out.println("enter montly salary");
//                 double monthlySalary = sc.nextDouble();
//                 emp[i] = new Fulltime(name, id, monthlySalary);
//             } else {
//                 System.out.println("enter house worked");
//                 int hoursworked = sc.nextInt();
//                 System.out.println("enter rate per work :");

//                 double rateperhour = sc.nextDouble();
//                 emp[i] = new PartTime(name, id, hoursworked, rateperhour);

//             }
//         }

//         System.out.println("----------enter full details ---------");
//         for(Employee var : emp){
//             var.displayEmployee();
//             System.out.println("salary :" + var.calculateSalary());
//             System.out.println("-------------------");
//         }

//     }
// }


// import java.util.*;

// // Abstract Class
// abstract class Vehicle {

//     // Final method (cannot be overridden)
//     final void startEngine() {
//         System.out.println("Engine started");
//     }

//     // Static method
//     static String getVehicleType() {
//         return "This is a Vehicle";
//     }

//     // Abstract method
//     abstract void drive();
// }

// // Car Class
// class Car extends Vehicle {

//     @Override
//     void drive() {
//         System.out.println("Car is driven using steering wheel");
//     }
// }

// // Motorcycle Class
// class Motorcycle extends Vehicle {

//     @Override
//     void drive() {
//         System.out.println("Motorcycle is driven using handle bars");
//     }
// }


// public class demo {

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.println("Choose Vehicle:");
//         System.out.println("1. Car");
//         System.out.println("2. Motorcycle");

//         int choice = sc.nextInt();

//         Vehicle v ;
            
//          // Parent reference

//         if (choice == 1) {
//             v = new Car();
//         } else {
//             v = new Motorcycle();
//         }

//         // Access static method
//         System.out.println(Vehicle.getVehicleType());

//         // Access final method
//         v.startEngine();

//         // Access overridden method
//         v.drive();

//         sc.close();
//     }
// }



// import java.util.*;

// abstract class Vehicle{
//     final void startEngine(){
//         System.out.println("engine start");
//     }

//     static String getVehicleType(){
//         return " this is an vehicle";
//     }

//     abstract void drive();
// }

// class Car extends Vehicle{
//     @Override
//     void drive(){
//         System.out.println("car drives");
//     }
// }

// class Bike extends Vehicle{
//     @Override
//     void drive(){
//         System.out.println("bike drives");
//     }
// }
// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter no of vehicles");
//         int n = sc.nextInt();

//         Vehicle [] v = new Vehicle[n];

//         for(int i=0;i<n;i++){
//             System.out.println("enter vehicle type");
//             int choice = sc.nextInt();

//             if(choice ==1){
//                 v[i] = new Car();
//             }else{
//                 v[i] = new Bike();
//             }
//         }
//         System.out.println("----------enter full details --------");

//         System.out.println(Vehicle.getVehicleType());

//         for(Vehicle var : v){
//               var.startEngine();
//               var.drive();
//         }
//     }
// }

//interface 

// import java.util.*;
// interface Vehicle {
//     void start();
//     void drive();
// }

// class Car implements Vehicle{
//     @Override
//     public void start(){
//         System.out.println("car starts");
//     }
//     @Override
//     public void drive(){
//         System.out.println("car drives");
//     }
// }

// public class demo{
// public static void main(String[] args){
//     Scanner sc = new Scanner(System.in);
//     int n = sc.nextInt();
//     Vehicle[] v = new Vehicle[n];

//     for(int i=0;i<n;i++){
//         v[i] = new Car();
//         v[i].drive();
//         v[i].start();
//     }

// }
// }


// import java.util.*;

// interface Payment{
//     void makepayment(double amount);
//     void displaypaymenttype();
// }

// class CreditCard implements Payment {
//     String cardnumber ;

//     CreditCard(String cardnumber){
//         this.cardnumber=cardnumber;
//     }
//     @Override
//     public void makepayment(double amount){
//         System.out.println(amount);
//     }
//     @Override
//     public void displaypaymenttype(){
//         System.out.println(cardnumber);
//     }
// }


// class Upi implements Payment {
//     String upi ;

//     Upi(String upi){
//         this.upi=upi;
//     }
//     @Override
//     public void makepayment(double amount){
//         System.out.println(amount);
//     }
//     @Override
//     public void displaypaymenttype(){
//         System.out.println(upi);
//     }
// }

// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter no of payments : ");
//         int n = sc.nextInt();

//         Payment[] pay = new Payment[n];

//         for(int i=0;i<n;i++){
//             System.out.println("payment type");
//             int choice = sc.nextInt();

//             if(choice==1){
//                 System.out.println("enter credit card number");
//                 String cardnumber = sc.next();
//                 pay[i] = new CreditCard(cardnumber);
//             }else{
//                 System.out.println("enter the upi payment");
//                 String upi = sc.next();
//                 pay[i] = new Upi(upi);
//             }
//         }
//         System.out.println("enter full details :");
//         for(Payment p : pay){
//             System.out.println("enter amount :");
//             double amount = sc.nextDouble();
//             p.displaypaymenttype();
//             p.makepayment(amount);
//         }
//     }
// }

// Exception handling :

// import java.util.*;

// // ABSTRACT CLASS
// abstract class Student {

//     String name;
//     int id;
//     int marks[];

//     // Constructor
//     Student(String name, int id, int marks[]) {
//         this.name = name;
//         this.id = id;
//         this.marks = marks;
//     }

//     // ABSTRACT METHOD
//     abstract void calculateResult();

//     // Normal method
//     void display() {
//         System.out.println("Student Name : " + name);
//         System.out.println("Student ID : " + id);
//     }
// }

// // CHILD CLASS
// class Result extends Student {

//     Result(String name, int id, int marks[]) {
//         super(name, id, marks);
//     }

//     // IMPLEMENTING ABSTRACT METHOD
//     void calculateResult() {

//         try {
//             int sum = 0;

//             // FOR LOOP
//             for(int i = 0; i < marks.length; i++) {

//                 if(marks[i] < 0 || marks[i] > 100) {
//                     throw new ArithmeticException("Invalid Marks Entered");
//                 }

//                 sum += marks[i];
//             }

//             double avg = sum / marks.length;

//             System.out.println("Total Marks : " + sum);
//             System.out.println("Average : " + avg);

//         }
//         catch(ArithmeticException e) {
//             System.out.println("Exception : " + e.getMessage());
//         }
//         catch(Exception e) {
//             System.out.println("Some Error Occurred");
//         }
//         finally {
//             System.out.println("Result calculation completed.\n");
//         }
//     }
// }

// // MAIN CLASS
// public class demo {

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         try {

//             System.out.println("Enter number of students:");
//             int n = sc.nextInt();

//             // FOR LOOP FOR MULTIPLE STUDENTS
//             for(int i = 0; i < n; i++) {

//                 System.out.println("\nEnter Student Name:");
//                 String name = sc.next();

//                 System.out.println("Enter Student ID:");
//                 int id = sc.nextInt();

//                 int marks[] = new int[3];

//                 System.out.println("Enter 3 Subject Marks:");

//                 for(int j = 0; j < 3; j++) {
//                     marks[j] = sc.nextInt();
//                 }

//                 // OBJECT USING ABSTRACT REFERENCE
//                 Student s = new Result(name, id, marks);

//                 s.display();
//                 s.calculateResult();
//             }

//         }
//         catch(InputMismatchException e) {
//             System.out.println("Invalid Input! Enter correct data type.");
//         }
//         catch(Exception e) {
//             System.out.println("Unexpected Error");
//         }
//         finally {
//             System.out.println("Program Ended Successfully");
//         }

//         sc.close();
//     }
// }


// import java.util.*;

// abstract class Student{
//     String name;
//     int id;
//     int marks[];

//     Student(String name,int id,int marks[]){
//         this.name=name;
//         this.id=id;
//         this.marks=marks;
//     }

//     abstract void calculateResult();

//     void displayStudent(){
//         System.out.println("name :" + name);
//         System.out.println("id :" + id);
//     }
// }

// class Result extends Student{

//     Result(String name,int id,int marks[]){
//         super(name, id, marks);
//     }

//     void calculateResult(){
//         try{
//             int sum =0;
//             for(int i=0;i<marks.length;i++){
//                 if(marks[i] <0 || marks[i] > 100){
//                     throw new ArithmeticException("invalid marks entered");
//                 }
//                 sum= sum+marks[i];
//             }

//             double avg = sum/marks.length;
//             System.out.println("total marks :" + sum);
//             System.out.println( "average :" + avg);
        
//     }catch(ArithmeticException e){
//         System.out.println("exception :" + e);
//     }catch(Exception e){
//         System.out.println("Some error occured");
//     }finally{
//         System.out.println("result calculation successful");
//     }
// }
// }

// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter no of students");
//         int n = sc.nextInt();

//         Student[] stu = new Student[n];
//         for(int i=0;i<n;i++){
//             System.out.println("enter student name");
//             String name = sc.next();
//            System.out.println("enter stident id :");
//            int id = sc.nextInt();
//            System.out.println("enter student 5 subject marks");

//            int marks[] =  new int[5];
//            for(int j=0;j<5;j++){
               
//                marks[j] = sc.nextInt();
//            }

//            stu[i] = new Result(name, id, marks);
//         }

//            System.out.println("enter full details");
//            for(Student var : stu){
           
            
//            var.displayStudent();
//            var.calculateResult();

//            }

          

           
//         }
//     }




// import java.util.*;

// class NotValidException extends Exception{
//     NotValidException(String s){
//          super(s);
//     }
// }

// public class demo{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         try{
//             int age = sc.nextInt();
//             if(age<18){
//                 throw new NotValidException("age should be more than 18");
//             }
//         }catch(NotValidException e){
//             System.out.println(e);
//         }catch(Exception e){
//             System.out.println(e);
//         }
//     }
// }
//---------------------------------------------------------------------------------------------------------------------
//
//
//
//
//
//
//
//
//
//
//
//
//---------------------------------------------------------------------------------------------------------------------


//methods
// import java.util.*;
// class Student{
//   String name;
//   int rollno;
//   String subject[];
//   int[] mark;

//   Student(String name, int rollno,int[] mark,String[] subject){
//     this.name = name;
//     this.rollno = rollno;
//     this.subject=subject;
//     this.mark = mark;

//   }

//   int calculateTotal(){
//     int total = 0;

//     for(int i=0;i<mark.length;i++){
//       total = total+mark[i];
//     }
//     return total;
//   }

//   double calculateAvg(){
//     int total = calculateTotal();

//     double average = (double)total/mark.length;
//     return average;
//   }

//   int findhighest(){
//     int highest = mark[0];

//     for(int i=0;i<mark.length;i++){
//       if(mark[i] > highest){
//         highest = mark[i];
//       }
//     }
// return highest;
    
//   }

//   boolean checkResult(){

//   double average = calculateAvg();

//   for(int i=0;i<mark.length;i++){
//     if(mark[i] < 40){
//       return false;
//     }
//   }
//   if(average >= 50){
//     return true;
//   }
//   return false;
  
// }


// void display(){
//     System.out.println("Student details :");
//     System.out.println("name :" + name);
//     System.out.println("roll no :" + rollno);

//     System.out.println("subject and marks :");
//     for(int i=0;i<subject.length;i++){
//       System.out.println(subject[i] +" "+ mark[i]);
//     }
//     System.out.println("total" + calculateTotal());
//     System.out.println("average" + calculateAvg());
//     System.out.println("highest mark" + findhighest());

//     if(checkResult()){
//       System.out.println("result : pass");
//     }else{
//         System.out.println("result : fail");
//     }
// }
// }
// public class Main {

// public static void main(String [] args){
//   Scanner sc = new Scanner(System.in);

//   System.out.print("enter name :");
//   String name = sc.nextLine();

//   System.out.print("enter the rollno");
//   int rollno = sc.nextInt();

//   System.out.print("enter no of subjects :");
//   int n = sc.nextInt();
//   sc.nextLine();
//   String[] subject = new String[n];
//   int[] mark = new int[n];

//   for(int i=0;i<n;i++){
//     System.out.println("enter subject :");
//     subject[i] = sc.nextLine();

//     System.out.println("enter the mark :");
//     mark[i] = sc.nextInt();

//     sc.nextLine();
//   }
//   Student s = new Student(name,rollno,mark,subject);
//   s.display();
//   sc.close();





//   }
// }


//---------------------------------------------------------------------------

// import java.util.*;
// class Employee{
//   String name;
//   double salary;

//   Employee(String name , double salary){
//     this.name = name;
//     this.salary=salary;
//   }


//   double calculateHRA(double salary){
//     double hra = salary * 20;
//     return hra;
//   }

//   double calculateDA(double salary){
//     double da = salary * 10;
//     return da;
//   }

//   double calculateTotal(double salary){
//     double hra = calculateHRA(salary);
//     double da = calculateDA(salary);

//     double total = salary + hra+da;
//     return total;
//   }

//   void display(){
//     System.out.println("enter the name :" + name);
//     System.out.println("enter the salary :" + salary);

//     System.out.println("hra :" + calculateHRA(salary));
//     System.out.println("da :" + calculateDA(salary));
//     System.out.println("total :" + calculateTotal(salary));


//   }
// }




// public class Main{
//    public static void main(String[] args){
//       Scanner sc = new Scanner(System.in);

//      System.out.println("enter the Employee name : ");
//      String name = sc.nextLine();

//      System.out.println("enter the salary");
//      double salary = sc.nextDouble();

//      Employee e = new Employee(name,salary);

//      e.display();

//      sc.close();

//  }
// }

//---------------------------------------------------------------------------
// ```java
// import java.util.Scanner;

// class Employee {

//     private String name;
//     private double salary;

//     // Setter for name
//     public void setName(String name) {
//         this.name = name;
//     }

//     // Getter for name
//     public String getName() {
//         return name;
//     }

//     // Setter for salary
//     public void setSalary(double salary) {
//         if (salary >= 0) {
//             this.salary = salary;
//         } else {
//             System.out.println("Invalid salary");
//         }
//     }

//     // Getter for salary
//     public double getSalary() {
//         return salary;
//     }
// }

// public class Main {

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         Employee e = new Employee();

//         System.out.print("Enter employee name: ");
//         String name = sc.nextLine();

//         System.out.print("Enter salary: ");
//         double salary = sc.nextDouble();

//         e.setName(name);
//         e.setSalary(salary);

//         System.out.println("Employee Name: " + e.getName());
//         System.out.println("Salary: " + e.getSalary());
//     }
}
//---------------------------------------------------------------------------
//inheritance 

// import java.util.*;



// class Person {
//     String name;
//     int age;

//     Person(String name, int age) {
//         this.name = name;
//         this.age = age;
//     }

//     void displayPerson() {
//         System.out.println("name :" + name);
//         System.out.println("age :" + age);
//     }
// }

// class Employee extends Person {
//     int empid;
//     double salary;

//     Employee(String name, int age, int empid, double salary) {
//         super(name, age);
//         this.empid = empid;
//         this.salary = salary;
//     }

//     void displayemployee() {
//         displayPerson();
//         System.out.println("enter empid :" + empid);
//         System.out.println("salary :" + salary);
//     }
// }

// class Manager extends Employee {
//     String department;

//     Manager(String name, int age, int empid, double salary, String department) {
//          super(name, age, empid, salary);
//          this.department = department;
//     }

//     void displayManger() {
//         displayemployee();
//         System.out.println("department :" + department);
//     }
// }

// public class demo {
//     public static void main(String[] args) {
    
        

//         // Run the Manager/Employee demo second
//         System.out.println("--- Employee Management Demo ---");
//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter total numbers");
//         int n = sc.nextInt();

//         Manager[] emp = new Manager[n];

//         for (int i = 0; i < n; i++) {
//             System.out.println("enter name");
//             String name = sc.next();
//             System.out.println("enter age");
//             int age = sc.nextInt();
//             System.out.println("enter empid :");
//             int empid = sc.nextInt();
//             System.out.println("enter salary :");
//             double salary = sc.nextDouble();
//             System.out.println("enter department :");
//             String department = sc.next();

//             emp[i] = new Manager(name, age, empid, salary, department);
//         }
        
//         System.out.println("enter full details");

//         for (Manager var : emp) {
//              System.out.println("-------------");
//              var.displayManger();
//              System.out.println("-------------");
//         }

//         sc.close();
//     }
// }

//---------------------------------------------------------------------------
```java
import java.util.Scanner;

class Employee {

    String name;
    int id;
    double salary;

    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    void displayEmployee() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {

    int teamSize;

    Manager(String name, int id, double salary, int teamSize) {
        super(name, id, salary);
        this.teamSize = teamSize;
    }

    void displayManager() {
        displayEmployee();
        System.out.println("Team Size: " + teamSize);
    }
}

class Developer extends Employee {

    String language;

    Developer(String name, int id, double salary, String language) {
        super(name, id, salary);
        this.language = language;
    }

    void displayDeveloper() {
        displayEmployee();
        System.out.println("Programming Language: " + language);
    }
}

class Tester extends Employee {

    String tool;

    Tester(String name, int id, double salary, String tool) {
        super(name, id, salary);
        this.tool = tool;
    }

    void displayTester() {
        displayEmployee();
        System.out.println("Testing Tool: " + tool);
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Manager array
        System.out.print("Enter number of managers: ");
        int n = sc.nextInt();
        sc.nextLine();

        Manager[] managers = new Manager[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Manager " + (i + 1));

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("ID: ");
            int id = sc.nextInt();

            System.out.print("Salary: ");
            double salary = sc.nextDouble();

            System.out.print("Team Size: ");
            int teamSize = sc.nextInt();
            sc.nextLine();

            managers[i] = new Manager(name, id, salary, teamSize);
        }

        // Display managers
        System.out.println("\n===== MANAGERS =====");

        for (Manager m : managers) {
            m.displayManager();
            System.out.println("----------------");
        }


        // Developer array
        System.out.print("\nEnter number of developers: ");
        int d = sc.nextInt();
        sc.nextLine();

        Developer[] developers = new Developer[d];

        for (int i = 0; i < d; i++) {

            System.out.println("\nEnter Developer " + (i + 1));

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("ID: ");
            int id = sc.nextInt();

            System.out.print("Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.print("Programming Language: ");
            String language = sc.nextLine();

            developers[i] =
                new Developer(name, id, salary, language);
        }

        // Display developers
        System.out.println("\n===== DEVELOPERS =====");

        for (Developer dev : developers) {
            dev.displayDeveloper();
            System.out.println("----------------");
        }


        // Tester array
        System.out.print("\nEnter number of testers: ");
        int t = sc.nextInt();
        sc.nextLine();

        Tester[] testers = new Tester[t];

        for (int i = 0; i < t; i++) {

            System.out.println("\nEnter Tester " + (i + 1));

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("ID: ");
            int id = sc.nextInt();

            System.out.print("Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.print("Testing Tool: ");
            String tool = sc.nextLine();

            testers[i] =
                new Tester(name, id, salary, tool);
        }

        // Display testers
        System.out.println("\n===== TESTERS =====");

        for (Tester test : testers) {
            test.displayTester();
            System.out.println("----------------");
        }

        sc.close();
    }
}
```

