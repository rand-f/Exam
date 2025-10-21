import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("----------------------question 1------------------------");
        //Write a Java program that accept three numbers from the user and print the largest number.

        System.out.println("Enter the first number ");
        int num1 =input.nextInt();
        System.out.println("Enter the second number ");
        int num2 =input.nextInt();
        System.out.println("Enter the third number ");
        int num3 =input.nextInt();

        if (num1>num2 && num1>num3){
            System.out.println("the largest is "+ num1);
        } else if (num2>num3) {
            System.out.println("the largest is "+ num2);
        } else {
            System.out.println("the largest is "+ num3);
        }


        System.out.println("==============================================================");
        System.out.println("\n----------------------question 2------------------------");
        // Write a Java program that accept a String and a number from the user,then print the character in the given index.

        input.nextLine();
        System.out.println("Enter the string");
        String s = input.nextLine();
        System.out.println("Enter index");
        int index = input.nextInt();
        if (index >= s.length()){
            System.out.println("this index is longer than the string");
        }else {
            System.out.println("The char at index " + index + " is " + s.charAt(index));
        }


        System.out.println("==============================================================");
        System.out.println("\n----------------------question 3------------------------");
        //Write a program to enter the numbers till the user wants and at the end it should display the sum entered.

        String stop="";
        int sum=0;

        while (!stop.equalsIgnoreCase("s")) {
            System.out.println("Enter number");
            int newNum= input.nextInt();
            sum+=newNum;
            input.nextLine();
            System.out.println("Enter s to stop or c to continue");
            stop = input.nextLine();
        }
        System.out.println("The sum is "+sum);


        System.out.println("==============================================================");
        System.out.println("\n----------------------question 4------------------------");
        // Write a Java program to find positive and negative numbers of a given array: [10, -21 , 30, 31, -25]

        int [] numbers ={10, -21 , 30, 31, -25};

        System.out.print("{");
        for (int g:numbers){
            System.out.print(" "+g+" ");
        }
        System.out.println("}");

        for (int i: numbers){
            if (i>0){
                System.out.println(i+ " is a positive number ");
            } else if (i<0){
                System.out.println(i+ " is a negative number ");
            } else{
                System.out.println(i+ " is a zero ");
            }
        }


        System.out.println("==============================================================");
        System.out.println("\n----------------------question 5------------------------");
        // Write a Java program to find the shortest word of a given array: [“Tuwaiq”, “Bootcamp” , “Student”,”JAVA”]

        String [] arr = {"Tuwaiq", "Bootcamp" , "Student","JAVA"};
        String shortest = arr[0];

        System.out.print("{");
        for (String g:arr){
            System.out.print(" "+g+" ");
        }
        System.out.println("}");

        for (String g : arr){
            if (g.length()<shortest.length()){
                shortest=g;
            }
        }

        System.out.println("the shortest word is "+shortest);
    }
}