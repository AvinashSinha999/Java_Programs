package J01_Java_Basic_Programs.String_Programs;

import java.util.Stack;

public class ValidParentheses_1 {
    public static void main(String[] args) {

        String input = "()";
        System.out.println("\nValid Parentheses : " + checkParentheses(input));

    }

    private static boolean checkParentheses(String input) {
        char[] charArray = input.toCharArray();

        Stack<Character> stack = new Stack<Character>();
        for (char currentChar : charArray) {
            if (currentChar == '(') {
                stack.push(currentChar);
            } else {
                if (currentChar == ')') {
                    if (stack.isEmpty()) {
                        return false;
                    } else {
                        char popChar = stack.pop();
                        if (popChar != '(') {
                            return false;
                        }
                    }
                }
            }
        }
        return stack.isEmpty();
    }
}