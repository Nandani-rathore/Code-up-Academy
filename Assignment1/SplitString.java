import java.util.Scanner;

public class SplitString {

    public static void split(String s, char delimiter) {
        int wordStart = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == delimiter) {
                for (int j = wordStart; j < i; j++) {
                    System.out.print(s.charAt(j));
                }
                System.out.println();
                wordStart = i + 1;
            }
        }
        for (int j = wordStart; j < s.length(); j++) {
            System.out.print(s.charAt(j));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("Enter the String:");
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        char delimiter = sc.next().charAt(0);

        split(input, delimiter);
        sc.close();
    }
}
