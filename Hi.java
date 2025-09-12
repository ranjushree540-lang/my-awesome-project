import java.util.Arrays;

public class ReverseArray {

    public static void main(String[] args) {
        int[] originalArray = {10, 20, 30, 40, 50};

        System.out.println("Original array: " + Arrays.toString(originalArray));

        reverseArray(originalArray);

        System.out.println("Reversed array: " + Arrays.toString(originalArray));
    }

    // Method to reverse the array in place
    public static void reverseArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            // Swap the elements
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            // Move pointers
            start++;
            end--;
        }
    }
}
