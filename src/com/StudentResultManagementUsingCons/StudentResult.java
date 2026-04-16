package com.StudentResultManagementUsingCons;

public class StudentResult {
	String StudentName;
	int Studentid;
	String courseName;
	double totalMarks;
	public StudentResult(String StudentName,int Studentid,String courseName,double totalMarks) {
		this.StudentName=StudentName;
		this.Studentid=Studentid;
		this.courseName=courseName;
		this.totalMarks=totalMarks;
		System.out.println("Student Record Created Successfully");
	}
	public void addMarks(double marks) {
		if(marks<=0) {
			System.out.println("Invalid marks entered");
		}else {
			totalMarks+=marks;
			System.out.println("This is the student updated marks"+totalMarks);
		}
	}
	public void calculateGrade(double totalMarks) {
		if(totalMarks<=0) {
			System.out.println("No marks available to calculate grade");
			return;
		}else if(totalMarks>=90) {
			System.out.println("Grade A");
		}else if(totalMarks>80) {
			System.out.println("Grade B");
		}else if(totalMarks>70) {
			System.out.println("Grade C");
		}else if(totalMarks>60) {
			System.out.println("Grade D");
		}else {
			System.out.println("Fail");
		}
		System.out.println("The Student Total Marks and grade:"+" "+totalMarks);
	}
}
