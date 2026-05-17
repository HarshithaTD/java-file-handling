package com.ps.demo;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
public class FileWrite {

	public static void main(String[] args) {
		
		try {
				
				FileWriter fw= new FileWriter("harshi.txt");
				fw.write(" Welcome to java");
				fw.close();
				System.out.println("file written");
			
		}
			catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}

}
