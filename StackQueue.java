import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class StackQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < t; i++) {
            String line = sc.nextLine();
            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (char c : line.toCharArray()) {
                if (Character.isLetter(c)) {
                    stack.push(c);
                } else if (c == '*' && !stack.isEmpty()) {
                    queue.add(stack.pop());
                }
            }

            StringBuilder out = new StringBuilder("[ ");
            while (!stack.isEmpty()) {
                out.append(stack.pop()).append(" ");
            }
            out.append("] [ ");
            while (!queue.isEmpty()) {
                out.append(queue.remove()).append(" ");
            }
            out.append("]");
            System.out.println(out);
        }
        sc.close();
    }
}