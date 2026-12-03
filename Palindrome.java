import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < t; i++) {
            String line = sc.nextLine().toLowerCase();
            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (char c : line.toCharArray()) {
                if (Character.isLetterOrDigit(c)) {
                    stack.push(c);
                    queue.add(c);
                }
            }

            boolean isPalindrome = true;
            while (!stack.isEmpty()) {
                if (!stack.pop().equals(queue.remove())) {
                    isPalindrome = false;
                    break;
                }
            }

            System.out.println(isPalindrome ? "Yes" : "No");
        }
        sc.close();
    }
}