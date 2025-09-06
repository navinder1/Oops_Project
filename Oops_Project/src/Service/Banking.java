package Service;

import java.util.Scanner;

import Entity.CreateLogin;
import Entity.Tans;
import MainClass.TransInfo;

abstract class BankingApp{
	public abstract void create();
	public abstract boolean login();
	public abstract void deposite(double dept);
	public abstract void withdraw(double wit);
	public abstract void Balance();
	
}
public class Banking extends BankingApp {
  Scanner sc=new Scanner(System.in);
  CreateLogin cl=new CreateLogin();
  TransInfo t1=new TransInfo();
	@Override
	public void create() {
		System.out.println("enter user name");
		cl.setFullName(sc.nextLine());
		System.out.println("enter email");
		cl.setEmail(sc.nextLine());
		System.out.println("enter password");
		cl.setPassword(sc.nextLine());
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean login() {
		// TODO Auto-generated method stub
		if(cl.getEmail()==null&&cl.getPassword()==null) {
			System.out.println("pls create your acc !");
			return false;
		}
		System.out.println("enter email");
		String e=sc.nextLine();
		System.out.println("enter password");
		String p=sc.nextLine();
		if(e.equals(cl.getEmail())&&p.equals(cl.getPassword())) {
			t1.transInfo();
		}else {
			System.out.println("enter  email and pass");
			
		}
		return true;
	}
	Tans t=new Tans();
	@Override
	public void deposite(double dept) {
		double d1=t.getBalance();
		d1=d1+dept;
		t.setBalance(d1);
		// TODO Auto-generated method stub
		
	}

	@Override
	public void withdraw(double wit) {
		// TODO Auto-generated method stub
		if(t.getBalance()<wit) {
			System.out.println("insuff bal");
		}
		else {
			double w=t.getBalance();
			w=w-wit;
			t.setBalance(w);
		}
		
	}

	@Override
	public void Balance() {
		// TODO Auto-generated method stub
		System.out.println(t.getBalance());
		
		
	}

}
