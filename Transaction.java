public class Transaction{
	String description;
	double amount;
	String category;
	String date;
	
	public Transaction(String description, double amount, String category, String date){
		this.description = description;
		this.amount = amount;
		this.category = category;
		this.date = date;
	}
	
	public void display(){
		System.out.printf("%-12s | %-10s | %-8.2f | %-10s%n", date, category, amount, description);
	}
}
	
