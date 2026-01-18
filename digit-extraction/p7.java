import java.util.*;
class Demo{
 public static void main(String[]args){
 Scanner sc = new Scanner(System.in);
  System.out.println("enter value :");
  int n = sc.nextInt();
  int rem = 0;
  int num = n;
  int temp = 0;
  int rev=0;
  while (0<num){
  rem= num%10;
 if(temp<rem){
  temp = rem;
}
  num = num/10;
}
  System.out.println(temp);
 
}
}