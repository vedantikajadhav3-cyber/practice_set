import java.util.*;
class Demo{
 public static void main(String[]args){
   Scanner sc = new Scanner(System.in);
  System.out.println("enter value :");
  int n = sc.nextInt();
  int fact=1;
  for( int i = n; 1<=i ; i--){
    fact = fact * i;
    }
   System.out.println(fact);
 }
}