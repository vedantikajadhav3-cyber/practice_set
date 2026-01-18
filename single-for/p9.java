import java.util.*;
class Demo{
 public static void main(String[]args){
   Scanner sc = new Scanner(System.in);
  System.out.println("enter value :");
  int n = sc.nextInt();
  int count = 0;
  for( int i = 1; i<=n ; i++){ 
    count++;
  }
System.out.print(count);
 }
}