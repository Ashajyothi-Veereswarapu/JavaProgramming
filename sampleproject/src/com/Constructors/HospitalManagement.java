package com.Constructors;

public class HospitalManagement {
 int pid;
 String pname;
 String disease;
 String doctor;
 HospitalManagement(){
	 pid=1;
	pname="asha";
	disease="headache";
	doctor="raju";
 }
 HospitalManagement(int a, String b, String c, String d){
	 this.pid= a;
	 this.pname=b;
	 this.disease=c;
	 this.doctor=d;
 }
	public static void main(String[] args) {
		HospitalManagement h1= new HospitalManagement();
		h1.hinfo();
		HospitalManagement h2= new HospitalManagement(2,"jyothi","cough","ramu");
		h2.hinfo();
				

	}
void hinfo() {
	System.out.println("patient id is:"+ pid); 
	System.out.println("patient name is:"+ pname);
	System.out.println("patient disease is :"+disease);
	System.out.println("doctor name is :"+ doctor);
	System.out.println("***********************************************************************************************");
	
}
}
