import java.util.*;
class Demo{
 public static void main(String[]args){
  Scanner sc = new Scanner(System.in);
  System.out.println("enter value :");
  int n = sc.nextInt();
  for( int i = n;i >= 1; i--){
   for(int j = n; j > i; j--){
    System.out.print(" ");
    }
   for(int j = 1; j < i; j++ ){
 System.out.print("*");
}
 for(int j = 1; j <= i; j++){
 System.out.print("*");
}
   System.out.println("");
  }
 }
}