import java.util.*;

public class NextGreaterElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        int[] scores = new int[n];
        System.out.println("Enter the scores:");
        for (int i = 0; i < n; i++) {
            scores[i] = sc.nextInt();
        }

        int[] nge = new int[n];
        Arrays.fill(nge, -1);
        Stack<Integer> stack = new Stack<>();

        // Traverse from end to start
        for (int i = n - 1; i >= 0; i--) {
            // Pop elements smaller or equal to current score
            while (!stack.isEmpty() && stack.peek() <= scores[i]) {
                stack.pop();
            }
            // If stack is not empty, top is the next greater
            if (!stack.isEmpty()) {
                nge[i] = stack.peek();
            }
            // Push current score to stack
            stack.push(scores[i]);
        }

        System.out.println("Next Greater Scores:");
        for (int i = 0; i < n; i++) {
            System.out.print(nge[i] + " ");
        }
        System.out.println();
        sc.close();
    }
}