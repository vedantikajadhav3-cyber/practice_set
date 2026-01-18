import java.util.*;
class Demo{
 public static void main(String[]args){
 Scanner sc = new Scanner(System.in);
  System.out.println("enter value :");
  int n = sc.nextInt();
  int rem = 0;
  int num = n;
  int sum = 0;
  while (0<num){
  rem= num%10;
  sum = sum + rem;
  num = num/10;
}
if(n%sum==0){
  System.out.println("harshad number");
 }
else{
System.out.println("not a harshad number");
}
}
}