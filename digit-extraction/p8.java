import java.util.*;
class Demo{
 public static void main(String[]args){
 Scanner sc = new Scanner(System.in);
  System.out.println("enter value :");
  int n = sc.nextInt();
  int rem = 0;
  int num = n;
  int small = 9;
  while (0<num){
  rem= num%10;
 if(rem < small){
     small= rem; 
   }
   num = num/10;
}
System.out.println(small);
}
}