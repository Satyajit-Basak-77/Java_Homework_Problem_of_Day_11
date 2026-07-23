package Java_Homework_Problem_of_Day_11;

import java.util.Scanner;

public class descending_selection_sort {
    public static void inputArray(int arr[]){
        Scanner sc = new Scanner(System.in);
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt(); 
        }
        sc.close();
    }
    public static void printArray(int arr[]){
        for (int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your size of array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        inputArray(arr);
        for(int i=0; i<size; i++){
            int biggest = i;
            for(int j=i+1; j<arr.length; j++ ){
                if(arr[biggest]<arr[j]){
                    int temp = arr[biggest];
                    arr[biggest] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.print("Your Sorted array is: ");
        printArray(arr);
        sc.close();
    }
}