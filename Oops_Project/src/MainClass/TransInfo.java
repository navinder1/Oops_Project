package MainClass;

import java.util.Scanner;

import Entity.Tans;
import Service.Banking;

public class TransInfo {
	public void transInfo() {
		Scanner sc = new Scanner(System.in);
		Banking b=new Banking();
		

		while (true) {
			System.out.println("select any one opt");
			System.out.println("1.deposite");
			System.out.println("2.withdraw");
			System.out.println("3.balance");
			System.out.println("4.exit");
			int n=sc.nextInt();
			switch (n) {
			case 1: {
				System.out.println("enter dept amount");
				double d=sc.nextDouble();
				b.deposite(d);
				break;
			}
			case 2:{
				System.out.println("enter dept amount");
				double d=sc.nextDouble();
				b.withdraw(d);
				break;
			}
			case 3:{
				b.Balance();
				break;
			}
			case 4:{
				System.exit(0);
			}
				
			default:
				System.out.println("pls select valid opt");
			}

		}
	}
}
