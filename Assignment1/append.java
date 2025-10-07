import java.util.Scanner;
public class append{
public static String appendfun(String s1,String s2){
String ans = "";
for(int i=0;i<s1.length();i++){
ans = ans + s1.charAt(i);
}

for(int i = 0 ;i<s2.length();i++){
ans = ans+s2.charAt(i);
}
return ans;


}

public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the first String:");
String s1 = sc.nextLine();
System.out.println("enter the second string to append:");
String s2 = sc.nextLine();
System.out.println("After Append answer is :"+appendfun(s1,s2));

sc.close();
}
}