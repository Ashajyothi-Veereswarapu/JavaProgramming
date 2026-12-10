package com.project;

public class Cricketer {
	static int country_id;
	static String country_name;
	int jersey_number;
	String cricketer_name;
	

	public static void main(String[] args) {
		country_id=1;
		country_name="india";
		System.out.println("country_id:"+country_id);
		System.out.println("country_name:"+country_name);
		Cricketer msd = new Cricketer();
		msd.jersey_number=7;
		msd.cricketer_name="kohli";
		System.out.println("jersey_number:"+msd.jersey_number);
		System.out.println("cricketer_name:"+msd.cricketer_name);
		// TODO Auto-generated method stub

	}

}
