import java.util.Scanner;

public class ShiftString{
public static void shift(String s,int n){
char[] chars=new char[s.length()];
int k=0;
for(int i=n;i<s.length();i++){
chars[k]=s.charAt(i);
k++;
}

for(int i=0;i<n;i++){
chars[k]=s.charAt(i);
k++;
}

for(int i=0;i<chars.length;i++){
System.out.print(chars[i]);
}

System.out.println();
}

public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter the String:");
System.out.println("Enter the no by which you wants to shift:");
String input=sc.nextLine();

int n=sc.nextInt();
shift(input,n);

sc.close();
}
}
