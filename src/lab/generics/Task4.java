package lab.generics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

class ArrayUtils {
    public static <T> void swap(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static <T> void reverse(T[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            swap(arr, left, right);
            left++;
            right--;
        }
    }

    public static <T> int count(T[] arr, T value) {
        int total = 0;
        for (T item : arr) {
            if (Objects.equals(item, value)) {
                total++;
            }
        }
        return total;
    }

    public static <T> List<T> repeat(T value, int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }
        List<T> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            result.add(value);
        }
        return result;
    }
}

public class Task4 {
    public static void main(String[] args) {
        Integer[] nums = {1, 2, 3, 2, 2};
        ArrayUtils.reverse(nums);
        System.out.println(Arrays.toString(nums));
        System.out.println(ArrayUtils.count(nums, 2));
        System.out.println(ArrayUtils.repeat("ab", 3));
    }
}