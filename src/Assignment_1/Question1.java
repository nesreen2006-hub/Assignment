import java.util.Arrays;

public class CloneArray {
    public static void main(String[] args) {
        int[] original = {10, 20, 30, 40, 50};

        // الطريقة الأولى: clone
        int[] cloned = original.clone();

        System.out.println("Original: " + Arrays.toString(original));
        System.out.println("Cloned: " + Arrays.toString(cloned));
    }
}