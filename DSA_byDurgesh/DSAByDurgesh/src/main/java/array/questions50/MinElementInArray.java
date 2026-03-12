package array.questions50;

public class MinElementInArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 100, 4, 5};
        minElement(arr);
    }

    private static void minElement(int[] arr) {
        int max = arr[0];
        for(int i =0;i<arr.length;i++)
        {
            if(arr[i]<max)
            {
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}
