package array.questions50;

public class AlternatePositions {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        alternate(arr);
    }

    private static void alternate(int[] arr)
    {
        for (int i = 0; i < arr.length; i+=2)
        {
//            if (i % 2 == 0)
//            {
                System.out.println(arr[i]);
 //           }
        }
    }
}
