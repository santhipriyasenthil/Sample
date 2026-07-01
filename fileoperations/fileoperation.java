package fileoperations;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

public class fileoperation {
	public static void main(String[] args) throws IOException {
		
		//to create a folder
		File f1=new File("D:\\Greens Tech\\Sample");
		f1.mkdir();
		
		//to create a subfolder
		File f2=new File("D:\\Greens Tech\\Sample\\Task1");
		f2.mkdirs();
		File f3=new File("D:\\Greens Tech\\Sample\\Task2");
		f3.mkdirs();
		
		//to create new file
		File f4=new File("D:\\Greens Tech\\Sample\\Task1\\Testing.txt");
		boolean newFile = f4.createNewFile();
		System.out.println(newFile);
		
		File f5=new File("D:\\Greens Tech\\Sample\\Task2\\Testing2.txt");
		boolean newFile2 = f5.createNewFile();
		System.out.println(newFile2);
		
		//can write
		File f6=new File("D:\\Greens Tech\\Sample\\Task2\\Testing2.txt");
		boolean canWrite = f6.canWrite();
		System.out.println(canWrite);
		FileUtils.write(f6,"Testing file");
		
		//can read
		File f7=new File("D:\\Greens Tech\\Sample\\Task2\\Testing2.txt");
		boolean canRead = f7.canRead();
		System.out.println(canRead);
		
		//to list the folder
		File f8=new File("D:\\Greens Tech\\Sample");
		File[] listFiles = f8.listFiles();
		System.out.println(listFiles);
		for(File f:listFiles) {
			System.out.println(f);
		}
		//exists
	boolean exists = f6.exists();
	System.out.println(exists);


		
	}

}
