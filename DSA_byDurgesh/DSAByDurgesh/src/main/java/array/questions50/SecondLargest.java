package array.questions50;

public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {34,12, 35, 1, 10, 1};
        secondLargest(arr);
    }

    private static void secondLargest(int[] arr) {
        int largest = 0;
        int secondLargest = 0;
        for(int i =0;i< arr.length;i++)
        {
            if(arr[i]>largest)
            {
                secondLargest = largest;
                largest = arr[i];
            }
            if(arr[i]>secondLargest && arr[i]<largest)
            {
                secondLargest = arr[i];
            }
        }
        System.out.println(secondLargest);
    }
}
