package jfs.Task1;
import java.util.Scanner;

public class DiscountCalculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	 Scanner obj = new Scanner(System.in);
			 
	System.out.print("Enter purchase amount:");
	double amount = obj.nextDouble();
	
	double discount = 0;
	
	if(amount <500) {
		discount =0;
	}else if(amount>=500 && amount <=1000) {
		discount = amount*0.10;
	}else {
		discount = amount*0.20;
	}
	double finalAmount = amount - discount;
	
	System.out.println("Discount:" + discount); 
	System.out.println("Final Payable Amount:"+ finalAmount);
	}

}
