import java.util.*;
class Demo{
 public static void main(String[]args){
 Scanner sc = new Scanner(System.in);
  System.out.println("enter value :");
  int n = sc.nextInt();
  int rem = 0;
  int num = n;
  int rev=0;
  while (0<num){
  rem= num%10;
  rev = rev *10+rem;
  num = num/10;
}
if(rev == n){
  System.out.println("palindrome");
 }
else{
System.out.println("not palindrome");
}
}
}