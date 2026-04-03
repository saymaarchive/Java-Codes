import java.util.Scanner;
public class PalindromeNestedloops{
public static void main(String[] args){
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter Start Range:"); 
  int L = sc.nextInt();
  System.out.println("Enter End Range:");
  int R = sc.nextInt();
  
  int digit=0;
  int count=0;
  for(int i=L; i<=R;i++){
    int original=0;
    int rev=0;
    original =i;
  int temp=i;
  while(temp>0){
  digit=temp%10;
  rev=rev*10+digit;
  temp=temp/10;
  }
  if(original==rev){
  count++;
  
  
  System.out.println(original);
  }}
  System.out.println("Total Palindrome numbers: "+count);
  }
  
  
}
