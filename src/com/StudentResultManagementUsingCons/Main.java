package com.StudentResultManagementUsingCons;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Student Name:");
		String Name=sc.nextLine();
		
		System.out.println("Enter Student Id:");
		int id=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Course Name:");
		String course=sc.nextLine();
		
		System.out.println("Enter First subject marks :");
		int firstSub=sc.nextInt();
		
		
		StudentResult obj=new StudentResult(Name,id,course,firstSub);
		int choice;
		do{
			System.out.println("\n***** Student Result*****");
            System.out.println("1. Add more subject marks: ");
            System.out.println("2. Calculate grade: ");
            System.out.println("3. View total marks: ");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice=sc.nextInt();
            switch(choice) {
            case 1:
            	System.out.println("Add more subject marks");
            	int second=sc.nextInt();
            	obj.addMarks(second);
            	break;
            case 2:
            	System.out.println("Calculate grade");
            	int totalMarks=sc.nextInt();
            	obj.calculateGrade(totalMarks);
            	break;
            case 3:
            	System.out.println("total Marks"+obj.totalMarks);
            	break;
            case 4:
            	System.out.println("Thank You! Result Processing Completed.");
            default:
                System.out.println("Invalid option");
            }
		}while(choice!=4);
		sc.close();
	}

}
