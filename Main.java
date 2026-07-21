import java.util.Scanner;
import java.util.Stack;

public class Main {

    public static int findLongestValid(String str) {

        Stack<Integer> indexStack = new Stack<>();
        indexStack.push(-1);

        int longest = 0;

        for (int i = 0; i < str.length(); i++) {

            char current = str.charAt(i);

            if (current == '(') {
                indexStack.push(i);
            } else {

                if (!indexStack.isEmpty()) {
                    indexStack.pop();
                }

                if (indexStack.isEmpty()) {
                    indexStack.push(i);
                } else {
                    int currentLength = i - indexStack.peek();

                    if (currentLength > longest) {
                        longest = currentLength;
                    }
                }
            }
        }

        return longest;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String str = input.nextLine();

        int answer = findLongestValid(str);

        System.out.println(answer);

        input.close();
    }
}