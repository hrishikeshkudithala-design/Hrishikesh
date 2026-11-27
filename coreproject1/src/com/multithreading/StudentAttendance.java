package com.multithreading;

class Student extends Thread{
	String name;
	double attendance;
	Student(String name, double attendance){
		this.name=name;
		this.attendance=attendance;
	}
	@Override
	public void run() {
		System.out.println("Student Name: "+name+" -> Attendance: "+attendance+"%");
	}
}

public class StudentAttendance {

	public static void main(String[] args) {
		Student s1 = new Student("Hrishikesh",95.5);
		Student s2 = new Student("Rahul",85.0);
		Student s3 = new Student("Sravan",80.5);
		s1.start();
		s2.start();
		s3.start();
	}

}
