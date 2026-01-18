import java.util.*;
class Demo{
 public static void main(String[]args){
   Scanner sc = new Scanner(System.in);
  System.out.println("enter value :");
  int n = sc.nextInt();
  int d = 5;
  for( int i = 1; i<=n ; i++){
    if(i%5==0){
    System.out.print(i+" ");
    }
  }
 }
}