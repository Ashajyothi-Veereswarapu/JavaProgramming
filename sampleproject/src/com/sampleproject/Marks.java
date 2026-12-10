package com.sampleproject;

public class Marks {
String name="Asha";
String id="N190075";
int marks=80;
void display() {
	System.out.println("name of student is:"+ name);
	System.out.println("id of student:"+ id);
}
void update(int marks) {
	this.marks=marks;
	System.out.println("updated marks:"+ this.marks);
}
String getname() {
	return name;
}
double calculation(int a, int b) {
	int sum = a+b;
	return sum;
}

	public static void main(String[] args) {
		Marks m1= new Marks();
		m1.display();
		m1.update(100);
      String name=m1.getname();
      System.out.println("name of student is :"+ name);
      double m= m1.calculation(80,100);
      System.out.println("total marks:"+ m);

	}

}
