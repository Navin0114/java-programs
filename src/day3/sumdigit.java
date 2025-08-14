package day3;
import java.util.Scanner;
public class sumdigit {

 public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int r=0;
		int s=0;
		while(a!=0) {
		r=r+(a%10);
				a=a/10;
		}
	}
} 