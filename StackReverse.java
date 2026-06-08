
import java.util.Stack;


public class StackReverse {

    public static void main(String[] args) {
        String str = "HELLO WORLD";
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            System.out.print(str.charAt(i));
            stack.push(str.charAt(i));
        }
        System.out.println(stack);

        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        System.out.println(sb);
    }
}