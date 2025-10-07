// replace string 
import java.util.Scanner;


public class ReplaceChar {
    public static void replaceChar(String str, char a, char b) {
    
        char[] array = new char[str.length()];

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == a) {
                chars[i] = b;  
            } else {
                chars[i] = str.charAt(i); 
            }
        }

        System.out.print("Result after replacement: ");
        for (int i = 0; i < chars.length; i++) {
            System.out.print(chars[i]);
        }
        System.out.println();
    }

public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

System.out.println("Enter a string:");
String input = sc.nextLine();

System.out.println("Enter character to replace:");
char oldChar = sc.next().charAt(0);

System.out.println("Enter new character:");
char newChar = sc.next().charAt(0);

replaceChar(input, oldChar, newChar); 
sc.close();
    }
}