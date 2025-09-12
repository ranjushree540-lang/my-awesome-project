public class Addition {

    public static void main(String[] args) {
        int num1 = 15;
        int num2 = 25;

        int sum = add(num1, num2);

        System.out.println("The sum of " + num1 + " and " + num2 + " is: " + sum);
    }

    // Method to add two numbers
    public static int add(int a, int b) {
        return a + b;
    }
}
