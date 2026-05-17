package com.ps.demo;
 import java.io.File;
import java.io.IOException;
 
public class FileCreation {
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	//name of the file which has to be created	
		String file_name="harshi.txt";
		
		
		File f=new File(file_name);
		// file 
		
		try {
			boolean res = f.createNewFile();
			if(res) {
				System.out.println("file created");
				
			}
			else {
				System.out.println("file is fail to create");
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
