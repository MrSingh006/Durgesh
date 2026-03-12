package array.arrayQuestions;

public class SumOfAllElements_3 {
    public static void main(String[] args) {
        int[] arr = {5, 8, 3, 10};
        System.out.println(sumElements(arr));
    }
    public static int sumElements(int[] arr)
    {
        int sum = 0;
        for(int n: arr)
        {
            sum += n;
        }
        return sum;
    }
}
