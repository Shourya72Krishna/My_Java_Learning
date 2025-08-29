package com.Student;

public class Student {
	private String Name;
	private String dept;
	private int roll;
	private int age;
	
	public String getname() {
		return Name;
	}
	
	public int getage() {
		return age;
	}
	
	public void setroll(int roll) {
		this.roll = roll;
	}
	
	public void setdept(String dept) {
		this.dept = dept;
	}
	
	public int getroll() {
		return roll;
	}
	
	public String getdept() {
		return dept;
	}
	
	public Student(String name, String dept, int roll, int age) {
		this.Name = name;
		this.dept = dept;
		this.roll = roll;
		this.age = age;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student S1 = new Student("Radhika", "Ai", 1232, 18);
		
		System.out.println("The name of student is: "+S1.getname());
		S1.setroll(20238);
		S1.setdept("AIML");
		System.out.println("The roll number of Student is: "+S1.getroll());
		System.out.println("The dept of student is: "+S1.getdept());
		System.out.println("The age of Student is: "+S1.getage()+" years");
	

	}

}
