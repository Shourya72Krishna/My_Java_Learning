package com.Student;

public class HostelStud extends RegularStud {
	String Hostelname;
	int roomno;

	public HostelStud(String name, int roll, int age, String dept, int attendance_percentage, String class_room,
			String HostelName, int roomno) {

		super(name, roll, age, dept, attendance_percentage, class_room);
		this.Hostelname = HostelName;
		this.roomno = roomno;
	}

	public void display() {
		super.display();
		System.out.println("The student resides in: " + Hostelname);
		System.out.println("The Hostel Room no. of student is: " + roomno);
	}

	public void payfee() {
		super.payfee();
		System.out.println("The student had also cleared the Hostel fee.");
	}
}
