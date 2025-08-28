package com.Student;

public class TestStudent {
	public static void main(String[] args) {
		stud s1 = new stud("Rohan", 1234, 18, "CSEAI");
		RegularStud s2 = new RegularStud("Kirti", 3424, 19, "AIML", 93, "AIML-D");
		HostelStud s3 = new HostelStud("Naman", 6473, 18, "IT", 95, "IT-C", "RadhaKrishna Bhawan", 103);

		s1.display();
		s2.display();
		s3.display();

		s1.payfee();
		s2.payfee();
		s3.payfee();

		stud.search(1234);
	}
}
