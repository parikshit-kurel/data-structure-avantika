import java.util.*;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class MagicalTreeCheck {

    // Recursive function to check and print details
    static boolean checkMagical(Node t1, Node t2) {
        if (t1 == null && t2 == null) return true;
        if (t1 == null || t2 == null) return false;

        System.out.println("\nChecking node value: " + t1.data + " vs " + t2.data);

        int sum1 = 0, sum2 = 0;
        if (t1.left != null) sum1 += t1.left.data;
        if (t1.right != null) sum1 += t1.right.data;
        if (t2.left != null) sum2 += t2.left.data;
        if (t2.right != null) sum2 += t2.right.data;

        System.out.println("Sum of child nodes -> Tree1: " + sum1 + " | Tree2: " + sum2);

        // Differences of identical child nodes
        if (t1.left != null && t2.left != null) {
            int diff = Math.abs(t1.left.data - t2.left.data);
            System.out.println("Difference of identical LEFT child nodes: " + diff);
            if (t1.data - t1.left.data != t2.data - t2.left.data) return false;
        }
        if (t1.right != null && t2.right != null) {
            int diff = Math.abs(t1.right.data - t2.right.data);
            System.out.println("Difference of identical RIGHT child nodes: " + diff);
            if (t1.data - t1.right.data != t2.data - t2.right.data) return false;
        }

        // Difference with parent
        if (t1.left != null && t2.left != null) {
            int d1 = Math.abs(t1.data - t1.left.data);
            int d2 = Math.abs(t2.data - t2.left.data);
            System.out.println("Difference with parent -> Tree1: " + d1 + " | Tree2: " + d2);
            if (d1 != d2) return false;
        }
        if (t1.right != null && t2.right != null) {
            int d1 = Math.abs(t1.data - t1.right.data);
            int d2 = Math.abs(t2.data - t2.right.data);
            System.out.println("Difference with parent -> Tree1: " + d1 + " | Tree2: " + d2);
            if (d1 != d2) return false;
        }

        return checkMagical(t1.left, t2.left) && checkMagical(t1.right, t2.right);
    }

    // Build tree using level order input
    static Node buildTree(Scanner sc, String treeName) {
        System.out.println("\nBuild " + treeName + " Tree");
        System.out.print("Enter ROOT node at level 1 (-1 to skip): ");
        int rootVal = sc.nextInt();
        if (rootVal == -1) return null;

        Node root = new Node(rootVal);
        Queue<Node> q = new LinkedList<>();
        q.add(root);

        int level = 2;
        while (!q.isEmpty()) {
            int size = q.size();
            while (size-- > 0) {
                Node curr = q.poll();
                if (curr == null) continue;

                System.out.print("Enter LEFT child of " + curr.data + " node at level " + level + " (-1 to skip): ");
                int leftVal = sc.nextInt();
                if (leftVal != -1) {
                    curr.left = new Node(leftVal);
                    q.add(curr.left);
                }

                System.out.print("Enter RIGHT child of " + curr.data + " node at level " + level + " (-1 to skip): ");
                int rightVal = sc.nextInt();
                if (rightVal != -1) {
                    curr.right = new Node(rightVal);
                    q.add(curr.right);
                }
            }
            level++;
        }
        return root;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Node root1 = buildTree(sc, "First");
        Node root2 = buildTree(sc, "Second");

        System.out.println("\nChecking Magical Conditions");

        if (checkMagical(root1, root2))
            System.out.println("\nThe given trees are MAGICAL!");
        else
            System.out.println("\nThe given trees are NOT magical!");
    }
}
