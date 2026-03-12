package array.searching;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array : ");
        int size  = sc.nextInt();

        int[] arr = new int[size];
        System.out.println("Enter the array value :");
        for(int i = 0; i<size;i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter target element : ");
        int target = sc.nextInt();
        int result = linearSearch(arr, target);
        System.out.println("Index is : "+result);
    }
    public static int linearSearch(int[] arr, int target)
    {
        int index = -1;
        for(int i = 0; i<arr.length;i++)
        {
            if(arr[i] == target)
            {
                index = i;
                break;
            }
        }
        return index;
    }
}
