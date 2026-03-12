package array.questions50;

import java.util.HashMap;
import java.util.Map;

public class OddEven {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        oddEven(arr);
    }

    private static void oddEven(int[] arr) {
        Map<String, Integer> map = new HashMap<>();
        int oddCounter =0;
        int evenCounter = 0;
        for(int i  = 0;i<arr.length;i++)
        {
            if(arr[i]%2 == 0)
            {
                map.put("Even",++evenCounter);
            }
            else
            {
                map.put("Odd",++oddCounter);
            }
        }
        System.out.println(map);
    }
}
