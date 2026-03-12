package array.questions50;

public class IsSorted {
    public static void main(String[] args) {
        int[] arr = {1, 2,10, 3, 4, 5};
        isArraySorted(arr);
    }

    private static void isArraySorted(int[] arr) {
        for(int i=0;i<arr.length-1;i++)
        {
            if(arr[i]<arr[i+1])
            {
                continue;
            }
            else
            {
                System.out.println("Not sorted");
                break;
            }
        }
    }
}
