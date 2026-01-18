import java.util.*;
class Demo{
 public static void main(String[]args){
 Scanner sc = new Scanner(System.in);
  System.out.println("enter value :");
  int n = sc.nextInt();
  int rem = 0;
  int rev = 0;
  int num = n;
  while (0<num){
  rem= num%10;
  rev = rev + rem;
  num = num/10;
  
  System.out.println(rem);
  }
}
}