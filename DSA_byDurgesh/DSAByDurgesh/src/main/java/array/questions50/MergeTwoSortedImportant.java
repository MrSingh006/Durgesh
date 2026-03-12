package array.questions50;

import java.util.Arrays;

public class MergeTwoSortedImportant {
    public static void main(String[] args) {
        int[] a = {1, 3, 5};
        int[] b = {2, 4, 6};
        merge(a, b);
    }

    private static void merge(int[] a, int[] b) {
        int[] arr = new int[a.length + b.length];

        int i=0;
        int j = 0;
        int k = 0;

        while (j<a.length && k<b.length)
        {
            if (a[j] < b[k])
            {
                arr[i] = a[j];
                j++;
                i++;
            }
            else
            {
                arr[i] = b[k];
                k++;
                i++;
            }
        }
        while(j<a.length)
        {
            arr[i] = a[j];
            j++;
            i++;
        }
        while(k<b.length)
        {
            arr[i] = b[k];
            k++;
            i++;
        }
        System.out.println(Arrays.toString(arr));
    }
}
