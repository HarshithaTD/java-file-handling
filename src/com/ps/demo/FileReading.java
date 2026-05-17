package com.ps.demo;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class FileReading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File f=new File("harshi.txt");
		try {
			Scanner sc=new Scanner(f);
			while(sc.hasNextLine()) {
				String a=sc.nextLine();
				System.out.println(a);
			}
		} 
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
