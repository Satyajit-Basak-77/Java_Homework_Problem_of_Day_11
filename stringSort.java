package Java_Homework_Problem_of_Day_11;

import java.util.Scanner;

public class stringSort {
    public static void inputArray(String arr[]){
        Scanner sc = new Scanner(System.in);
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextLine(); 
        }
        sc.close();
    }

    public static void printArray(String arr[]){
        for (int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your size of array: ");
        int size = sc.nextInt();
        String arr[] = new String[size];
        inputArray(arr);
        for(int i=0; i<size-1; i++){
            for(int j=0; j<arr.length-1-i; j++){
                if(arr[j].compareTo(arr[j+1]) >=0){
                    String temp = arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println("Your Sorted array is: ");
        printArray(arr);
    }
}