package array.arrayQuestions;

public class CountOccurrences_4 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 2, 5};
        int target = 2;
        countOccurrences(arr,target);
    }
    public static void countOccurrences(int[] arr,int target)
    {
        int counter = 0;
        for(int i = 0; i<arr.length;i++)
        {
            if(arr[i] == target)
            {
                counter++;
            }
        }
        System.out.println(counter);
    }
}
