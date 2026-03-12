package array.questions50;

public class SecondSmallest {
    public static void main(String[] args) {
        int[] arr = {12, 13, 11, 15, 14};
        secondSmallest(arr);
    }

    private static void secondSmallest(int[] arr) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for(int i = 0; i<arr.length;i++)
        {
            if(arr[i]<smallest)
            {
                secondSmallest = smallest;
                smallest = arr[i];
            }
            else if(arr[i] < secondSmallest && arr[i]>smallest)
            {
                secondSmallest = arr[i];
            }
        }
        System.out.println(secondSmallest);
    }
}
