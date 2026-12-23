package Assignment_1;

import java.util.Arrays;
import java.util.Random;

public class Question2 {

        public static void main(String[] args) {
            int[] arr = {10, 20, 30, 40, 50};
            System.out.println("Before: " + Arrays.toString(arr));

            Random rand = new Random();
            int indexToRemove = rand.nextInt(arr.length); // يختار رقم عشوائي

            int[] newArr = new int[arr.length - 1];
            int j = 0;
            for (int i = 0; i < arr.length; i++) {
                if (i != indexToRemove) {
                    newArr[j++] = arr[i];
                }
            }

            System.out.println("Removed element: " + arr[indexToRemove] + " at index " + indexToRemove);
            System.out.println("After: " + Arrays.toString(newArr));
        }
}