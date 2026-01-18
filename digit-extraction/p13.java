import java.util.*;
class Demo{
 public static void main(String[]args){
 Scanner sc = new Scanner(System.in);
  System.out.println("enter value :");
  int n = sc.nextInt();
 int last = n%10;
  int rem = 0;
  int num = n;
  while (0<num){
  rem= num%10;
  num = num/10;
}
  System.out.println("first digit: "+rem);
  System.out.println("last digit: "+last);
 
}
}