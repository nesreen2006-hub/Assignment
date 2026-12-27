package Assignment_1;

public class Question4 {

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println("Before: " + Arrays.toString(arr));

        for (int i = 0, k = arr.length - 1; i < k; i++, k--) {
            int temp = arr[i];
            arr[i] = arr[k];
            arr[k] = temp;
        }

        System.out.println("After Reverse: " + Arrays.toString(arr));
    }
}

