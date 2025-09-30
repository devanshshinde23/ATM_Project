package Project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class ATM {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("org.postgresql.Driver");
		
		String url = "jdbc:postgresql://localhost:5432/fct";
		
		String username = "postgres";
		
		String password ="23162003";
		
		Connection cn = DriverManager.getConnection(url,username,password);
		
		String s="CREATE TABLE IF NOT EXISTS Data(Id int, Name varchar(100),Contact varchar(20), Address varchar(100), AccNo varchar(20),Balance int Default 0,PRIMARY KEY(Id))";
		
		Statement st = cn.createStatement();
		
		st.executeUpdate(s);
		
		while(true) {
		
		System.out.println("-----------Welecome User---------------");
		System.out.println("");
		System.out.println(" Choose any One Option from below : ");
		System.out.println("");
		
		System.out.println(" 1. New Registration ");
		System.out.println(" 2. Deposite Money ");
		System.out.println(" 3. Withdraw Money");
		System.out.println(" 4. Check Balance ");
		System.out.println(" 5. Check Users Data");
		System.out.println(" 6. Exit ");
		
		Scanner sc = new Scanner(System.in);
		System.out.println("");
		System.out.println("Enter Any number from above list :");
		
		int Choice = sc.nextInt();
		
		switch(Choice) {
		case 1: 
			RegisterUser(cn ,sc);
			break;
			
		case 2:
			DepositeMoney(cn,sc);
			break;
		
		case 3 :
			WithdrawMoney(cn,sc);
			break;
	
		case 4:
			CheckBalance(cn,sc);
			break;
		
		case 5:
			UserData(cn,sc);
			break;
			
		case 6:
			System.out.println("Thank you ! Visite again ");
			cn.close();
			sc.close();
			break;
		
		default :
			System.out.println("Enter correct Choice ");
			
		}
		
		
		}
		
	
	}



private static void RegisterUser(Connection cn , Scanner sc ) throws SQLException {
	String reg ="insert into Data values (?,?,?,?,?)";
	
	PreparedStatement ps =cn.prepareStatement(reg);
	
	System.out.println("Enter your Id : ");
	int id = sc.nextInt();
	ps.setInt(1, id);
	sc.nextLine();
	
	while(true) {
	System.out.println("Enter Your Name : ");
	String Name = sc.nextLine();
	
	if(Name.matches("[a-zA-Z ]+")) {
		ps.setString(2, Name);
		break;
	}else {
		System.out.println("Enter Valid Name Which Contains only alphabets and spaces ");
	}
	
	
	}
	
	while(true) {
	System.out.println("Enter your contact Number :");
	String contact =sc.next();
	
	if(contact.length()== 10 && contact.matches("\\d+")) {
		ps.setString(3, contact);
		break;
	}
	else {
		System.out.println("Enter 10 digit valid phone number ");
	}
	}
	
	
	
	System.out.println("Enter your Address :");
	String Address = sc.next();
	ps.setString(4, Address);
	
	System.out.println("Enter Your Account Number :");
	String Accno= sc.next();
	ps.setString(5, Accno);
	
	System.out.println("Registration Successfully !!!");
	
	ps.executeUpdate();
	
}	



private static void DepositeMoney(Connection cn, Scanner sc) throws SQLException {
	
	String dep="update Data set balance= balance + ? where id=?";
	
	PreparedStatement pd = cn.prepareStatement(dep);
	while(true) {
	System.out.println("Enter Id :");
	int UserId =sc.nextInt();
							
	System.out.println("Enter Amount : ");
	int deposite = sc.nextInt();
	
	
	pd.setInt(1, deposite);
	pd.setInt(2,UserId);
	
	int row =pd.executeUpdate();
	if(row>0) {
		System.out.println("Amount deposite Successfully .");
		break;
	}
	else {
		System.out.println("User not found . Enter valid user ID ");
		
	}
	
	}
}


private static void WithdrawMoney(Connection cn,Scanner sc) throws SQLException {
	while(true) {
	String Balance = "select balance from data where id =?";
	
	PreparedStatement psb = cn.prepareStatement(Balance);
	
	System.out.println(" Enter your ID : ");
	int userid =sc.nextInt();
	
	System.out.println(" Enter Amount :");
	int amt = sc.nextInt();
	
	psb.setInt(1, userid);
	
	ResultSet r3 = psb.executeQuery();
	
	if(r3.next()) {
		int balance = r3.getInt("balance");
		
		if(balance>=amt) {
			String withdraw ="update data set balance = balance-? where id=?";
			
			PreparedStatement pw = cn.prepareStatement(withdraw);
			pw.setInt(1, amt);
			pw.setInt(2, userid);
			
			int row = pw.executeUpdate();
				if(row > 0) {
					System.out.println("Amount Withdraw Successfully ");
				}
				else 
				{
					System.out.println("Error");
				}
				break;
			
		}
		else 
		{
			System.out.println("Insufficient Bank Balance ! Your current balance is : "+balance);
		
		}
	}
	else {
		System.out.println("User not Found ! Enter valid user id ");
	}

	}
}

private static void CheckBalance(Connection cn ,Scanner sc) throws SQLException{
	
	String bal ="select balance from Data where id=? ";
	
	PreparedStatement pb =cn.prepareStatement(bal);
	
	
	
	System.out.println("Enter your id : ");
	int userId =sc.nextInt();
	pb.setInt(1, userId);
	
	ResultSet r = pb.executeQuery();
	
	while(r.next()) {
		int balance = r.getInt("balance");
		if(balance >0) {
			System.out.println("Your Account Balance is : "+balance);
		}else 
		{
			System.out.println("Your Current Balance is 0");
		}
		
	}
}

private static void UserData(Connection cn, Scanner sc) throws SQLException {
	
	String retrive ="select * from Data";
	
	PreparedStatement ps =cn.prepareStatement(retrive);
	
	ResultSet r=ps.executeQuery();
	System.out.println("   Id    		"+"  Name	"+"	Contact 	"+" 	Address 	"+"Account Number "+"       Balance 	");
	System.out.println("---------------------------------------------------------------------------------------------------------------------");
	while(r.next()) {
		System.out.println("  "+r.getInt("id")+"            "+r.getString("name")+" 		"+r.getString("contact")+"		"+r.getString("address")+"		"+r.getString("accno")+"		"+r.getInt("balance"));
	}
	System.out.println();
	System.out.println();
	
	

}

}

