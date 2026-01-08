package com.jsp.jdbccruddatabase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class TrainerCrud {
	private static String URL="jdbc:postgresql://localhost:5432/qsp";
	private static String user="postgres";
	private static String pass="root";
	private static Scanner sc =new Scanner(System.in);	
	static Connection con ;
	static {
		
		try {
			Class.forName("org.postgresql.Driver");
			
			 con = DriverManager.getConnection(URL,user,pass);
			
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
		
	}
	
	public static void insert()
	{
		try {
			PreparedStatement ps =con.prepareStatement("insert into trainer values(?,?,?,?)");
			System.out.println("Inserting Data Enter following details:----");
			System.out.println("Enter id: ");
			ps.setInt(1, sc.nextInt());
			System.out.println("Enter name: ");
			ps.setString(2, sc.next());
			System.out.println("Enter phone: ");
			ps.setLong(3, sc.nextLong());
			System.out.println("Enter salary: ");
			ps.setDouble(4, sc.nextDouble());
			
			int rows = ps.executeUpdate();
			
			System.out.println(rows +"rows Afftected...!");
			
			System.out.println("Do yo want to enter another one data:");
			System.out.println("YES: 1");
			System.out.println("NO: 2");
			int op = sc.nextInt();
			if(op==1)
			{
				TrainerCrud.insert();
			}
			else if(op==2)
			{
				System.out.println("Thank you...!");
				
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	public static void update()
	{
		try {
			System.out.println();
			System.out.println("------------- what you want to Update: ------------- ");
			System.out.println();
			System.out.println("---- Choose one option and enter option number ---- ");
			System.out.println("Name: 1");
			System.out.println("Phone: 2");
			System.out.println("Salary: 3");
			System.out.println("Name and phone: 4");
			System.out.println("Name and Salary: 5");
			System.out.println("phone and Salary: 6");
			System.out.println("Name and phone and Salary: 7");
			
			int input =sc.nextInt();
			 PreparedStatement ps;
			
			 if(input<=6&&input>=1)
			{
				 op:
				switch(input) 
				{
				
				case 1:
				{ 
					ps =con.prepareStatement("update trainer set name = ? where id =?");
					System.out.println("Enter new  name:");
					ps.setString(1,sc.next());
					System.out.println("Enter existing id:?");
					ps.setInt(2, sc.nextInt());
					int n = ps.executeUpdate();
					System.out.println(n+"rows affected...");
					//
					System.out.println("Do yo want to Update another name:");
					System.out.println("YES: 1");
					System.out.println("NO: 2");
					int op = sc.nextInt();
					if(op==1)
					{
						TrainerCrud.update();
					}
					else if(op==2)
					{
						System.out.println("Thank you...!");
						
					}
					break;
				}
				case 2:{
					ps =con.prepareStatement("update trainer set phone = ? where id =?");
					System.out.println("Enter phone number:");
					ps.setLong(1,sc.nextLong());
					System.out.println("Enter existing id: ?");
					ps.setInt(2, sc.nextInt());
					int n = ps.executeUpdate();
					System.out.println(n+"rows affected...");
					System.out.println("Do yo want to Update another phone:");
					System.out.println("YES: 1");
					System.out.println("NO: 2");
					int op = sc.nextInt();
					if(op==1)
					{
						TrainerCrud.update();
					}
					else if(op==2)
					{
						System.out.println("Thank you...!");
						
					}
					break;
					
				}
				case 3:
				{
					ps =con.prepareStatement("update trainer set salary = ? where id =?");
					System.out.println("Enter New Salary: ?");

					ps.setDouble(1,sc.nextDouble());
					
					System.out.println("Enter existing id:?");

					ps.setInt(2, sc.nextInt());
					
					int n = ps.executeUpdate();
					System.out.println(n+"rows affected...");
					
					System.out.println("Do yo want to Update another salary:");
					System.out.println("YES: 1");
					System.out.println("NO: 2");
					int op = sc.nextInt();
					if(op==1)
					{
						TrainerCrud.update();
					}
					else if(op==2)
					{
						System.out.println("Thank you...!");
						
					}
					break;
					
					
				}
				
				case 4:
				{	
					ps =con.prepareStatement("update trainer set name = ? , phone =? where id =?");
					System.out.println("Enter New name: ?");

					ps.setString(1,sc.next());
					
					System.out.println("Enter New phone: ?");

					ps.setLong(2, sc.nextLong());
					System.out.println("Enter Existing id: ?");

					ps.setInt(3, sc.nextInt());
					
					int n = ps.executeUpdate();
					System.out.println(n+"rows affected...");
					System.out.println("Do yo want to Update another name and phone:");
					System.out.println("YES: 1");
					System.out.println("NO: 2");
					int op = sc.nextInt();
					if(op==1)
					{
						TrainerCrud.update();
					}
					else if(op==2)
					{
						System.out.println("Thank you...!");
						
					}
					break;
					
				}
				case 5:
				{
					ps =con.prepareStatement("update trainer set name = ? , salary =? where id =?");
					System.out.println("Enter New Name: ?");

					ps.setString(1,sc.next());
					
					System.out.println("Enter New salary: ?");

					ps.setDouble(2, sc.nextDouble());
					System.out.println("Enter Existing id: ?");

					ps.setInt(3, sc.nextInt());
					
					int n = ps.executeUpdate();
					System.out.println(n+"rows affected...");
					System.out.println("Do yo want to Update another name and salary:");
					System.out.println("YES: 1");
					System.out.println("NO: 2");
					int op = sc.nextInt();
					if(op==1)
					{
						TrainerCrud.update();
					}
					else if(op==2)
					{
						System.out.println("Thank you...!");
						
					}
					break;
					
					
					
					
					
				}
				case 6:
					
				{
					ps =con.prepareStatement("update trainer set phone = ? , salary =? where id =?");
					System.out.println("Enter New phone: ?");

					ps.setLong(1,sc.nextLong());
					
					System.out.println("Enter New salary: ?");

					ps.setDouble(2, sc.nextDouble());
					System.out.println("Enter Existing id: ?");

					ps.setInt(3, sc.nextInt());
					
					int n = ps.executeUpdate();
					System.out.println(n+"rows affected...");
					System.out.println("Do yo want to Update another phone and salary:");
					System.out.println("YES: 1");
					System.out.println("NO: 2");
					int op = sc.nextInt();
					if(op==1)
					{
						TrainerCrud.update();
					}
					else if(op==2)
					{
						System.out.println("Thank you...!");
						
					}
					break;
					
					
				}
				case 7:
				{
					ps =con.prepareStatement("update trainer set name=?, phone = ? , salary =? where id =?");
					
					System.out.println("Enter New name: ?");
					ps.setString(1,sc.next());
					
					System.out.println("Enter New phone: ?");
					ps.setLong(2,sc.nextLong());
					
					System.out.println("Enter New salary: ?");

					ps.setDouble(3, sc.nextDouble());
					System.out.println("Enter Existing id: ?");

					ps.setInt(3, sc.nextInt());
					
					int n = ps.executeUpdate();
					System.out.println(n+"rows affected...");
					System.out.println("Do yo want to Update another name and phone and salary:");
					System.out.println("YES: 1");
					System.out.println("NO: 2");
					int op = sc.nextInt();
					if(op==1)
					{
						TrainerCrud.update();
					}
					else if(op==2)
					{
						System.out.println("Thank you...!");
						
					}
					break;
					
					
					
					
				}
			
				default :{
					System.out.println("Something went wrong ");
				}
					
				
				
				}
			}else {
				System.out.println("You have Choosen wrong number: ");
				System.out.println("Please enter correct number:  ");
				TrainerCrud.update();
				
			}
			
						
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
	}
	public static void delete()
	{
		
		try {
				PreparedStatement ps = con.prepareStatement("delete from trainer where id = ?");
				
				
				System.out.println("Do you want to delete one row Or Multiple rows: ");
				System.out.println("Choose one option: ");
				System.out.println(" One Row: 1");
				System.out.println(" Multiple Rows: 2");
				int op=sc.nextInt();
				
				if(op>=1&&op<=2)
				{
					switch(op)
					{
					case 1:
					{
						ps = con.prepareStatement("delete from trainer where id = ?");
						System.out.println("Enter id to delete: ");
						
						ps.setInt(1, sc.nextInt());
						int n=ps.executeUpdate();
						System.out.println(n+"row deleted..!");
						
						
						System.out.println("Do yo want to delete more rows:");
						System.out.println("YES: 1");
						System.out.println("NO: 2");
						int input = sc.nextInt();
						if(input==1)
						{
							TrainerCrud.delete();
						}
						else if(input==2)
						{
							System.out.println("Thank you...!");
							
						}
						break;
					}
					case 2:
					{
						int ct=0;
						
						System.out.println("How many records you want to delete");
						int numOfRows=sc.nextInt();
						int[] a= new int[numOfRows];
						System.out.println("Enter respective ID's to delete: ");
						
						for(int i=0;i<numOfRows;i++)
						{
							a[i]=sc.nextInt();
							System.out.println("Enter Next id:");
						}
						for(int i=0;i<a.length;i++)
						{
							ps = con.prepareStatement("delete from trainer where id in(?)");
							ps.setInt(1, a[i]);
							ct+=ps.executeUpdate();
							
						}
						
			
						System.out.println(ct+"row deleted..!");
						System.out.println();
						System.out.println("Do yo want to delete more rows:");
						System.out.println("YES: 1");
						System.out.println("NO: 2");
						int more = sc.nextInt();
						if(more==1)
						{
							TrainerCrud.delete();
						}
						else if(more==2)
						{
							System.out.println("Thank you...!");
							
						}
						else {
							
							System.out.println("Please select corect option: ");
							TrainerCrud.delete();
							
						}
						break;
						
					}
					
					}
				}
				else {
					System.out.println("Choose Correct Option: ");
					TrainerCrud.delete();
				}
			
			
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		
		
		
	}
	public static void fetchAll()
	{
		
	    try {
		
	    	
	    	PreparedStatement	ps = con.prepareStatement("select * from trainer");
			
		       ResultSet rs=ps.executeQuery();
		       System.out.println();
		       System.out.println("-----------------* Trainer Table *-----------------");
		       System.out.println();
		       System.out.println("     id        name              phone                  salary");
		       System.out.println("________________________________________________________________");
		       System.out.println();
		       while(rs.next())
		       {
		    	  System.out.print("    "+rs.getInt(1)+"      "); 
		    	  System.out.print("    "+rs.getString(2)+"       ");
		    	  System.out.print("    "+rs.getLong(3)+"       ");
		    	  System.out.print("    "+rs.getDouble(4));
		    	  System.out.println();
			       System.out.println();

		    	   
		       }
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public static void fetchById()
	{
		 int id=0;
		 int count=0;
		 boolean flag=false;
		 int more=0;
		 try {
		    	PreparedStatement	ps = con.prepareStatement("select * from trainer");
				
			       ResultSet rs=ps.executeQuery();
				
		    System.out.println("Do you Want one Record OR Multiple Records by id: ");
		    System.out.println("one record: 1");
		    System.out.println("Multiple Record: 2");
		    int record =sc.nextInt();
		    
		    switch(record)
		    {
		    case 1:
		    {
		    	
		    	System.out.println("Please enter id: ");
		    	id = sc.nextInt();
		
			      
			      
			       if(id>=0)
			       { 
			    	   System.out.println();
			    	   System.out.println("-----------------* Trainer Table *-----------------");
				       System.out.println();
				       System.out.println("     id        name              phone                  salary");
				       System.out.println("________________________________________________________________");
				       System.out.println();
			    	   
			       while(rs.next())
			       {
			    	   
			    	   if(id==(rs.getInt(1))) 
			    	   {
			    		   flag=true;
			    		  System.out.print("    "+rs.getInt(1)+"      "); 
				    	  System.out.print("    "+rs.getString(2)+"       ");
				    	  System.out.print("    "+rs.getLong(3)+"       ");
				    	  System.out.print("    "+rs.getDouble(4)+"  ");
				    	  System.out.println();
					      System.out.println();
					      count++;
			    	   }
			       }
			    if(flag)
			       {
			    	   System.out.println(count+"Rows Selected....!");
			    	   System.out.println();
			    	   
			       }else {
			    	   System.out.println(id+" is Not Present..");
			    	   System.out.println();
			    	   System.out.println("Enter existing id: ");
			    	   TrainerCrud.fetchById();
			    	   System.out.println();
			    	   
			       }
			       
			      }
			       
			        
					System.out.println("Do yo want another record:");
					System.out.println("YES: 1");
					System.out.println("NO: 2");
					 more=sc.nextInt();
					if(more==1)
					{
						TrainerCrud.fetchById();
					}
					else if(more==2)
					{
						System.out.println("Thank you...!");
						
					}
					else {
						
						System.out.println("Please select corect option: ");
						TrainerCrud.fetchById();
						
					}
				break;
		    	
		    }
		    case 2:
		    {
		    	
		    	System.out.println("How many records you want:  ");
		    	int size= sc.nextInt();
		    	int [] arr=new int[size];
		    	for(int i=0;i<size;i++)
		    	{
		    		System.out.println("enter id: ");
		    		arr[i]=sc.nextInt();
		    		
		    		
		    	}
		    	int[]temp = new int[size];
		    	int k=0;
			     
			    	  int i=0;
			    	  if(size>=0)
				       { 
				    	   System.out.println();
				    	   System.out.println("-----------------* Trainer Table *-----------------");
					       System.out.println();
					       System.out.println("     id        name              phone                  salary");
					       System.out.println("________________________________________________________________");
					       System.out.println();
				    	   
				       while(rs.next()&&i<size)
				       {
				    	   
				    	   if(arr[i]==(rs.getInt(1))) 
				    	   {
				    		   flag=true;
				    		  System.out.print("    "+rs.getInt(1)+"      "); 
					    	  System.out.print("    "+rs.getString(2)+"       ");
					    	  System.out.print("    "+rs.getLong(3)+"       ");
					    	  System.out.print("    "+rs.getDouble(4)+"  ");
					    	  System.out.println();
						      System.out.println();
						      count++;
						      i++;
				    	   }
				    	   else {
				    		   System.out.println(k);
				    		   temp[k]=arr[i];
				    		   k++;
				    		  
				    	   }
				       
				      
				       
				      }
				       
				        
					
					
			    	  
			    	  
			    	  
			    	  
			    	  
			      }
			    	  
			      if(k>0) {
				       for(int r=0;r<size;r++)
				       {
				    	   System.out.println(temp[r]+"id is Not Present..");
				    	   System.out.println();
				    	   
				    	   
				       }
				       }
				       if(flag)
				       {
				    	   System.out.println(count+"Rows Selected....!");
				    	   System.out.println();
				    	   
				       }else {
				    	   System.out.println("Enter existing id: ");
				    	   TrainerCrud.fetchById();
				    	   System.out.println();
				       }
				   	System.out.println("Do yo want another record:");
					System.out.println("YES: 1");
					System.out.println("NO: 2");
					 more=sc.nextInt();
					if(more==1)
					{
						TrainerCrud.fetchById();
					}
					else if(more==2)
					{
						System.out.println("Thank you...!");
						
					}
					else {
						
						System.out.println("Please select corect option: ");
						TrainerCrud.fetchById();
						
					}
			     
		    }
		    
		    
		    }
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		
	}
	public static void main(String[] args) {
		boolean flag=true;
		for(;flag;)
		{
			
			System.out.println();
			System.out.println();
			System.out.println("---------- Welcome to Trainer Table ----------");
			System.out.println("*** Which Operation you want to perform ***");
			System.out.println("Insert Operation: 1");
			System.out.println("Update Operation: 2");
			System.out.println("Delete Operation: 3");
			System.out.println("Fetch Details: 4");
			System.out.println("Close Project: 5");
			
			int option=sc.nextInt();
			
			switch(option) {
			case 1:
			{
				TrainerCrud.insert();
				break;
			}
			case 2:{
				TrainerCrud.update();
				break;
			}
			case 3:
			{
				TrainerCrud.delete();
				break;
			}
			case 4:
			{
				System.out.println("Do you want All Data or by id(perticular data)");
				System.out.println("All: 1");
				System.out.println("By id: 2");
				int data=sc.nextInt();
				switch(data)
				{
				case 1:
				{
					TrainerCrud.fetchAll();
					
					break;
				}
				case 2:
				{
					TrainerCrud.fetchById();
					break;
				}
				
				
				
				}break;
				
			}
			case 5:
			{
				flag=false;
				break;
			}
			default :
			{
				System.out.println("Choose 1 | 2 | 3 | 4 | 5 " );
			}
			}
			
		}
		
		
		
	}
}
