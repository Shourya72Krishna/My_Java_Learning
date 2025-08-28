package com.Student;

public class stud {
	String name;
	int roll;
	int age;
	String dept;

	final String clg = "KIET";

	public stud(String name, int roll, int age, String dept) {
		this.name = name;
		this.roll = roll;
		this.age = age;
		this.dept = dept;
	}

	public void display() {
		System.out.println("The name of Student is: " + name + "\nThe roll no. is: " + roll + "\nThe dept is: " + dept
				+ "\nThe age is: " + age);
	}

	public void payfee() {
		System.out.println("The student " + name + " has paid all the dues.\n");
	}

	public static void search(int roll) {
		System.out.println("On searching by roll no.....The Roll no. is: " + roll);
	}

	public static void search(String name, String dept) {
		System.out.println(
				"On Searching by the Name and Department, the Student is " + name + " from the department of " + dept);
	}

}
