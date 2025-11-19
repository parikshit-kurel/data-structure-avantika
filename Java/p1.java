import java.util.Scanner;

class p1
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char a = sc.next().charAt(0); // Accepts a single character from user
        System.out.println("You entered: " + a);
        sc.close();
    }
}