package Assignment_1;

public class Question3 {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        Scanner input = new Scanner(System.in);

        System.out.println("Array: " + Arrays.toString(arr));
        System.out.print("Enter element to remove: ");
        int element = input.nextInt();

        int count = 0;
        for (int num : arr) {
            if (num == element) count++;
        }

        int[] newArr = new int[arr.length - count];
        int j = 0;
        for (int num : arr) {
            if (num != element) {
                newArr[j++] = num;
            }
        }

        System.out.println("After removing " + element + ": " + Arrays.toString(newArr));
        input.close();
    }
}