import java.util.Scanner;
import java.util.ArrayList;

public class WalletWise{

	public static void saveToFile(ArrayList<Transaction> history){
		try(java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter("wallet.txt"))){
			for(Transaction t : history){
				writer.println(t.description + "," + t.amount + "," + t.category + "," + t.date);
			}
			System.out.println("Data saved to wallet.txt!");
		}
		catch(java.io.IOException e){
			System.out.println("Error saving file : " + e.getMessage());
		}
	}
	
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		ArrayList<Transaction> history = new ArrayList<>();
		
		try(java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader("wallet.txt"))){
			String line;
			while((line = reader.readLine()) != null){
				String[] parts = line.split(",");
				if(parts.length == 4){
					history.add(new Transaction(parts[0], Double.parseDouble(parts[1]), parts[2], parts[3]));
				}
			}
		}
		catch(java.io.FileNotFoundException e){
		}
		catch(java.io.IOException e){
			System.out.println("Error loading history");
		}
		
		
		while(true){
			System.out.println("\n WALLET WISE MENU  ");
			System.out.println("1. Add Expense");
			System.out.println("2. View All History");
			System.out.println("3. Total & Budget");
			System.out.println("4. Filter By Category");
			System.out.println("5. Exit");
			System.out.println("Choose an option : ");
			
			int choice = scanner.nextInt();
			scanner.nextLine();
			
			if(choice == 5){
				saveToFile(history);
				System.out.println("Goodbye");
				break;
			}
			if(choice == 1){
				System.out.print("Enter Desctription : ");
				String desc = scanner.nextLine();
				
				System.out.print("Enter Amount : ");
				double amt = scanner.nextDouble();
				scanner.nextLine();
				
				System.out.print("Enter Category : ");
				String cat = scanner.nextLine();
				
				System.out.print("Enter Date (DD/MM/YYYY):");
				String date = scanner.nextLine();
				
				Transaction t = new Transaction(desc, amt, cat, date);
				history.add(t);
				
				System.out.println("Successfully added!");
				
			}else if(choice == 2){
				System.out.println("  TRANSACTION HISTORY  ");
				System.out.printf("%-12s | %-10s | %-8s | %-10s%n", "Date", "Category", "Amount", "Description");
				
				for(Transaction t : history){
					t.display();
				}
			}else if(choice == 3){
				double total = 0;
				for(Transaction t : history){
					total += t.amount;
				}
				System.out.println("  BUDGET SUMMARY  ");
				System.out.printf("Total Spent : %.2f%n", total);
				
				double budgetLimit = 500.00;
				if(total > budgetLimit){
					System.out.println("WARNING, you have exceeded your budget of " + budgetLimit + "!");
				}else{
					System.out.println("You are within budget.");
				}
				
			}else if(choice == 4){
				System.out.print("Enter category to filter by: ");
				String filterCat = scanner.nextLine();
				
				System.out.println("\n   " + filterCat.toUpperCase() + " EXPENSES   ");
				boolean found = false;
				
				for(Transaction t : history){
					if(t.category.equalsIgnoreCase(filterCat)){
						t.display();
						found = true;
					}
				}
				if(!found){
					System.out.println("No expenses found in this category.");
				}
			}
					
		}
		scanner.close();
	}
}

