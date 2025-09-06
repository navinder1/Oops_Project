package MainClass;

import java.util.Scanner;

import Service.Banking;

public class MainClass {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	Banking b=new Banking();
	while(true) {
		
		System.out.println("select opt");
		System.out.println("1.login");
		System.out.println("2.create acc!");
		int opt=sc.nextInt();
		switch (opt) {
		case 1: {
			b.login();
			break;
		}
		case 2:{
			b.create();
			break;
		}
		default:
			
		}
	}
	
}
}
