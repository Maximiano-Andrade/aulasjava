package application;

import java.io.File;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a folder path: ");
		String strPath = sc.nextLine();
		
		File path = new File(strPath);
		
		File[] folders = path.listFiles(File::isDirectory);
		
		System.out.println("FOLDERS:");
		for(File folder: folders) {
			System.out.println(folder);
		}
		//C:\Users\maxim\files
		
		System.out.println("FILES:");
		File[] files = path.listFiles(File::isFile);
		for(File file: files) {
			System.out.println(file);
		}
		
		// cria pasta pelo programa
		boolean sucees = new File(strPath + "\\subdir").mkdir();
		
		
		sc.close();
	}

}
