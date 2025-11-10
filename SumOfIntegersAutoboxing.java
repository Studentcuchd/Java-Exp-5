
import java.util.ArrayList;
import java.util.Scanner;

public class SumOfIntegersAutoboxing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers separated by space:");
        String input = sc.nextLine();

        String[] tokens = input.split("\\s+");
        for (String token : tokens) {
            Integer num = Integer.parseInt(token); // String → int → autoboxed to Integer
            numbers.add(num);
        }

        int sum = 0;
        for (Integer num : numbers) {
            sum += num; // unboxing: Integer → int
        }

        System.out.println("Sum of integers: " + sum);
        sc.close();
    }
}
