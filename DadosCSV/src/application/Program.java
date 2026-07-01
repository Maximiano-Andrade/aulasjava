package application;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.entitties.Produto;

public class Program {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		List<Produto> list = new ArrayList<>();
		
		System.out.println("Enter file path: ");
		String sourceFileStr = sc.nextLine();
		
		File sourceFile = new File(sourceFileStr);
		String sourceFolderStr = sourceFile.getParent();
		
		boolean success = new File(sourceFolderStr + "\\out").mkdir();
		
		String targetFileStr = sourceFolderStr + "\\out\\summary.csv";
		
		try(BufferedReader br = new BufferedReader(new FileReader(sourceFileStr))){
			
				String itemCSV = br.readLine();
				while(itemCSV != null) {
					
					String[] fields = itemCSV.split(",");
					String name = fields[0];
					double price = Double.parseDouble(fields[1]);
					int quantity = Integer.parseInt(fields[2]);
					
					list.add(new Produto(name, price, quantity));
					
					itemCSV = br.readLine();
				}
				
				try(BufferedWriter bw = new BufferedWriter(new FileWriter(targetFileStr))){
					
					for(Produto item: list) {
						bw.write(item.getName() + "," + String.format("%.2f",item.total()));
						bw.newLine();
					}
					
					System.out.println(targetFileStr + " CREATED");
					
				}catch(IOException e) {
					System.out.println("Error writing file: "+ e.getMessage());
				}
			
		} catch(IOException e) {
			System.out.print("Error writing file: "+ e.getMessage());
		}
		
		
		sc.close();
		
	}

}
