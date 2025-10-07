import java.util.Scanner;

public class Pallindrome{

public static int pallindromeFun(String s){

int i = 0;
int j = s.length()-1;
while(i<j){
if(s.charAt(i) == s.charAt(j) ){

i++;
j--;
}
else{
return 0;
}

}
return 1;
}


public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the string");
String s1 = sc.nextLine();
int ans = pallindromeFun(s1);
if (ans == 1) {
System.out.println("The string is a palindrome");
} else {
System.out.println("The string is NOT a palindrome");       
}

sc.close();
}
}