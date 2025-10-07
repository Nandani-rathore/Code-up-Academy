import java.util.Scanner;

public class ReverseString{

public static void reverse(String s){

char[] chars=new char[s.length()];
int k=0;
for(int i=s.length()-1;i>=0;i--)
{

chars[k]=s.charAt(i);
k++;
}

for(int i=0;i<chars.length;i++)
{
System.out.print(chars[i]);
}
System.out.println();
}
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the string to reverse:");
String input=sc.nextLine();
reverse(input);
sc.close();
}
}
