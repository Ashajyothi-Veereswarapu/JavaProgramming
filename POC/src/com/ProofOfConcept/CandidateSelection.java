package com.ProofOfConcept;

import java.util.Scanner;

public class CandidateSelection {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Welcome to Recruitment process");
		System.out.println("Candidate eligiblility Verification");
		System.out.println("---------------------------------------------------------------------------");
		System.out.println("Lets check your eligibility for the interview");
		System.out.println("enter true or false for questions asked");
System.out.println("is graduated?");
boolean g= sc.nextBoolean();
if (g==true) {
	System.out.println("Graduation verified");
	System.out.println("is btech?");
	boolean b = sc.nextBoolean();
	if(b==true) {
		System.out.println("B.tech candidate is eligible");
		System.out.println("enter your CGPA in Btech");
		float points= sc.nextFloat();
		if (points>=7.0) {
			System.out.println("Academic criteria satisfied");
			System.out.println("is there any backlogs?enter the number");
			int blog= sc.nextInt();
			if(blog==0) {
				System.out.println("No active backlogs.");
				System.out.println("Do you have communication skills?");
				boolean com= sc.nextBoolean();
				if(com==true) {
					System.out.println("communication skills satisfied");
					System.out.println("Do you have technical skills");
					boolean ts=sc.nextBoolean();
					if(ts==true) {
						System.out.println("technical round eligible");
						System.out.println("has internship experience?");
						boolean ie=sc.nextBoolean();
						if(ie==true) {
							System.out.println("internship experience accepted");
							System.out.println("has certification?");
							boolean cer= sc.nextBoolean();
							if(cer==true) {
								System.out.println("certification is accepted");
								System.out.println("are you ready to relocate?");
								boolean relocate=sc.nextBoolean();
								if(relocate==true) {
									System.out.println("relocate as soon possible if selected in interview");
									System.out.println("Dou you have laptop?");
									boolean laptop = sc.nextBoolean();
									if(laptop==true) {
										System.out.println("system availability confirmed");
										System.out.println("30 days notice period mandatory are you ok?");
										boolean np =sc.nextBoolean();
										if(np==true) {
											System.out.println("Congratulations you are eliguble");
											System.out.println("come to office tomorrow for next rounds of interview");
										}
										else {
											System.out.println("Notice period is mandatory");
										}
									}
									else {
										System.out.println("Laptop required");
									}
								}
								else {
									System.out.println("relocate is needed");
								}
							}
							else {
								System.out.println("Certification is needed");
							}
						}
						else {
							System.out.println("internship preffered");
						}
					}
					else {
						System.out.println("Technical skils required");
					}
				}
				else {
					System.out.println("improve your communication skills");
				}
			}
			else {
				System.out.println("clear your backlogs");
			}
		}
		else {
			System.out.println("Minimum percentage not met");
		}
	}
	else {
		System.out.println("sorry,only btech graduates are eligible");
	}
}
else {
	System.out.println("Graduation is mandatory ,please check for jobs that related your skills");
}
	}

}
