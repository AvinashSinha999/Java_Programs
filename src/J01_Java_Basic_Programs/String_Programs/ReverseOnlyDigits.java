package J01_Java_Basic_Programs.String_Programs;

public class ReverseOnlyDigits {
    public static void main(String[] args) {

        String input = "abc123";

        char[] charArray = input.toCharArray();

        System.out.println("\nInput : " + new String(charArray));

        int left = 0;
        int right = charArray.length - 1;

        while (left < right) {
            if (!Character.isDigit(charArray[left])) {
                left++;
            } else if (!Character.isDigit(charArray[right])) {
                right--;
            } else {
                char temp = charArray[left];
                charArray[left] = charArray[right];
                charArray[right] = temp;
                left++;
                right--;
            }
        }

        System.out.println("\nOutput : " + new String(charArray));
    }
}