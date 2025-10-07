import java.util.Scanner;

public class SpliceClass{

    public static void splice(String s, int start, int length) {
        char[] ans = new char[s.length() - length];
        int k = 0;

        for (int i = 0; i < s.length(); i++) {
            if (i < start || i >= start + length) {
                ans[k] = s.charAt(i);
                k++;
            }
        }

        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i]);
        }
        System.out.println();
    }



  public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int s = sc.nextInt();
        int l = sc.nextInt();

        splice(str, s, l);
        sc.close();
    }
}