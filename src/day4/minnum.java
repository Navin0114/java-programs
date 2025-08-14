package day4;
import java.util.Scanner;
public class minnum {

public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Size:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		for(int i=0;i<arr.length;i++) {
			int a=sc.nextInt();
			arr[i]=a;
		}System.out.print("MIN:");int min=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(min<arr[i]) {
			min=arr[i];	
		}}System.out.println(min);
	}

}