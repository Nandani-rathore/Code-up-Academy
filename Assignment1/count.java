// count the no of the words  in the string 
import java.util.Scanner;

public class count{


public static int countfun(String s){
int count = 0;
int start = 0;
int end = s.length()-1;

// remove extra space from the start and end 
while(start <= end && s.charAt(start) == ' '){
start++;
}

while(end>= start && s.charAt(end) == ' '){
end--;
}

// count actual words
for(int i = start ; i<=end;i++){
if(s.charAt(i) == ' '){
count++;

while(i <= end && s.charAt(i) == ' '){
i++;
}
}
}

return count+1;   // +1 becuase for last word there is no space 

}

public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the string:");
String s = sc.nextLine();
System.out.println("The count of the words:"+countfun(s));
sc.close();
}

}