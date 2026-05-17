package com.ps.demo;

import java.io.File;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

public class FOS {

	public static void main(String[] args)  {
		File f= new File("demo.txt");
		
		try {
			
			FileOutputStream fos = new FileOutputStream(f);
			String text="Welcom to java ";
			byte[] b=text.getBytes();
			System.out.println(Arrays.toString(b));
			fos.write(b);
			fos.close();
			System.out.println("written successfully");
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
		
}
