package com.Student;

public class RegularStud extends stud {
	int attendance_percentage;
	String class_room;

	public RegularStud(String name, int roll, int age, String dept, int attendance_percentage, String class_room) {

		super(name, roll, age, dept);
		this.attendance_percentage = attendance_percentage;
		this.class_room = class_room;
	}

	public void payfee() {
		System.out.println("The Student " + name + " paid the tuition fee + libary fee + Lab Fee\n");
	}

	public void display() {
		super.display();
		System.out.println("The attendance percentage of student is: " + attendance_percentage
				+ "\nThe class of Student is: " + class_room);

	}
}
