package Java_Homework_Problem_of_Day_11;
import java.util.*;
public class descending_bubble_sort {
    public static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Size of Your Number list: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        for(int i=0; i<size; i++){
            arr[i]= sc.nextInt();
        }
        for(int i=0; i<size-1; i++){
            for(int j=0; j<size-1-i; j++){
                if(arr[j+1]>arr[j]){
                    int temp = arr[j+1];
                    arr[j+1]= arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println("Your Descending Sorted list is: ");
        printArr(arr);
        System.out.println("Smallest = " + arr[0]);
        System.out.println("Biggest = " + arr[arr.length -1]);
        sc.close();
    }
}