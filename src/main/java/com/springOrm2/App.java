package com.springOrm2;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.springOrm2.Dao.EmployeeDao;
import com.springOrm2.entities.Employee;


public class App 
{
    public static void main( String[] args )
    {
      
        
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(JpaConfig.class);

        EmployeeDao empDao = context.getBean(EmployeeDao.class);

//        // Insert
//        Employee e = new Employee(105, "Rohit", 9876554487l,"kanpur");
//         empDao.insert(e);
//        System.out.println("Inserted!");
//
//        // Fetch
//        System.out.println(empDao.getEmployee(105));
//
//        // Update
//        e.setEmp_city("hajipur");
//        empDao.update(e);
//        
//        // Fetch All query
//        List<Employee> allEmp = empDao.getAllEmployee();
//        for (Employee em : allEmp) {
//            System.out.println(em);
//        }
//
//        // Delete
//      //EmployeeDao.delete(101);
        
        
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        boolean go=true;
        while(go) {
        	System.out.println("PRESS 1 for add new Emplopyee");
        	System.out.println("PRESS 2 for display all Emplopyee");
        	System.out.println("PRESS 3 for get details of single Employee");
        	System.out.println("PRESS 4 for delete Emplopyee");
        	System.out.println("PRESS 5 for update Employee");
        	System.out.println("PRESS 6 for add exit");
        	
        	try {
        		int input=Integer.parseInt(br.readLine());
        		switch (input) {
				case 1:
					// add new Employee
					try { 
						System.out.println("Enter Employee Id:");
					    int id = Integer.parseInt(br.readLine());

					    System.out.println("Enter Employee Name:");
					    String name = br.readLine();

					    System.out.println("Enter Employee Phone:");
					    long phone = Long.parseLong(br.readLine());

					    System.out.println("Enter Employee City:");
					    String city = br.readLine();

					    Employee emp = new Employee(id, name, phone, city);
					    empDao.insert(emp);
					    System.out.println("Employee added successfully.");
					  } catch (Exception e) {
					    System.out.println("Error adding employee: " + e.getMessage());
					  }
					break;
					
                case 2:
					// display all Employee
                	try {
                	    List<Employee> employees = empDao.getAllEmployee();
                	    if (employees.isEmpty()) {
                	      System.out.println("No employees found.");
                	    } else {
                	      System.out.println("List of Employees:");
                	      for (Employee emp : employees) {
                	        System.out.println(emp);
                	      }
                	    }
                	  } catch (Exception e) {
                	    System.out.println("Error retrieving employees: " + e.getMessage());
                	  }
					break;
                
                case 3:
					// get single Employee
                	try {
                	    System.out.println("Enter Employee ID to fetch:");
                	    int id = Integer.parseInt(br.readLine());

                	    Employee emp = empDao.getEmployee(id);
                	    if (emp != null) {
                	      System.out.println("Employee details:");
                	      System.out.println(emp);
                	    } else {
                	      System.out.println("Employee with ID " + id + " not found.");
                	    }
                	  } catch (Exception e) {
                	    System.out.println("Error retrieving employee: " + e.getMessage());
                	  }
					break;
					
                case 4:
					// delete Emplopyee
                	 try {
                	        System.out.println("Enter Employee ID to delete:");
                	        int id = Integer.parseInt(br.readLine());

                	        empDao.delete(id);
                	        System.out.println("Employee with ID " + id + " deleted successfully.");
                	    } catch (Exception e) {
                	        System.out.println("Error deleting employee: " + e.getMessage());
                	    }
					break;
					
                case 5:
                	//update Employee
                	try {
                	    System.out.println("Enter Employee ID to update:");
                	    int id = Integer.parseInt(br.readLine());

                	    Employee emp = empDao.getEmployee(id);
                	    if (emp == null) {
                	      System.out.println("Employee with ID " + id + " not found.");
                	      break;
                	    }

                	    System.out.println("Enter new Employee Name (current: " + emp.getName() + "):");
                	    String name = br.readLine();

                	    System.out.println("Enter new Employee Phone (current: " + emp.getEmp_phoneNum() + "):");
                	    long phone = Long.parseLong(br.readLine());

                	    System.out.println("Enter new Employee City (current: " + emp.getEmp_city() + "):");
                	    String city = br.readLine();

                	    // Update fields
                	    emp.setName(name);
                	    emp.setEmp_phoneNum(phone);
                	    emp.setEmp_city(city);

                	    empDao.update(emp);
                	    System.out.println("Employee updated successfully.");
                	  } catch (Exception e) {
                	    System.out.println("Error updating employee: " + e.getMessage());
                	  }
                	break;
                	
                case 6:
                	//
                	go=false;
                	break;
				default:
					 System.out.println("Invalid selection! Please choose a valid option from the menu.");
					break;
				}
				
			} catch (Exception e) {
				System.out.println("Invalid Input Try with another one!! ");
				System.out.println(e.getMessage());
			}
        }
    
        System.out.println("Thankyou using my application");
        System.out.println("See you soon!!");
        context.close();
        
    }
}
