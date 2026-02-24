import java.util.Scanner;
import java.util.Stack;

public class UseCase11PalindromeCheckerApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Input text: ");
        String input = sc.nextLine();

        Stack<Character> stack = new Stack<>();

        // Push each character into the stack
        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }

        boolean isPalindrome = true;

        // Pop from stack and compare with original string
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) != stack.pop()) {
                isPalindrome = false;
                break;
            }
        }

        System.out.print("Is it a palindrome? ");
        if (isPalindrome) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        sc.close();
    }
}