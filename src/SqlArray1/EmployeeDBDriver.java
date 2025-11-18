package SqlArray1;

public class EmployeeDBDriver {

	public static void main(String[] args) {
		
		EmployeeDB ref = new EmployeeDB("chaitanya" , "jadhav");
		ref.login("chaitanya","jadhav");

		ref.addEmployee("Smith",7369,20,7902,"Clerk","17/12/1980",800.0,0.0);
		ref.addEmployee("Allen",7499,30,7698,"Salesman","20/02/1981",1600.0,300.0);
		ref.addEmployee("Ward",7521,30,7698,"Salesman","22/20/1981",1250.0,500.0);
		ref.addEmployee("jones",7566,20,7839, "Manager", "02/04/1981", 2975.0,0.0);
		ref.addEmployee("Martin",7654,30,7698,"Salesman", "28/09/1981",1250.0,1400.0);
		ref.addEmployee("Blake",7698,30,7839,"Manager", "01/05/1981", 2850.0,0.0);
		ref.addEmployee("Clark",7782,10,7839,"Manager","09/06/1981",2450.0,1000.0);
		ref.addEmployee("Scott",7788,20,7566,"Analyst","19/04/1987",3000.0,1250.0);
		ref.addEmployee("King",7839,10,-1,"President","17/11/1981",5000.0,0.0);
		ref.addEmployee("Turner",744,30,7698,"Salesman","08/09/1981",1500.0,0.0);
		ref.addEmployee("Adams",7876,20,7788,"Clerk", "23/05/1987",1100.0,0.0);
		ref.addEmployee("James",7900,30,7698,"Clerk", "03/12/1981",950.0,0.0);
		ref.addEmployee("Ford",7902,20,7566, "Analyst","03/12/1981", 3000.0,0.0);
		ref.addEmployee("Miller",7934,10,7782,"clerk","23/01/1982",1300.0,0.0);
		
		System.out.println("------------------Employee DB----------------");
		ref.showDb();
		
		System.out.println("*********************************************");
		System.out.println("");
		System.out.println("--------------------Manager------------------");
		ref.searchByJob("Manager");
		System.out.println("*********************************************");		
		System.out.println("");
		System.out.println("-------------------President-----------------");
		ref.searchByJob("president");
		System.out.println("*********************************************");		
		System.out.println("");
		System.out.println("----------------Department No.10--------------");
		ref.searchByDeptNo(10);
		System.out.println("*********************************************");		
		System.out.println("");
		System.out.println("----------------Department No.20--------------");
		ref.searchByDeptNo(20);
		System.out.println("*********************************************");		
		System.out.println("");
		System.out.println("----------------Department No.30--------------");
		ref.searchByDeptNo(30);
		System.out.println("*********************************************");		
		System.out.println("");
		
		//ref.searchBySal1(0);
		//ref.searchBySal2(0);
		//ref.searchBySal3(0);
		
		//ref.searchByEmployeeWorkingUnderManager("");
		
		//ref.searchByCommisson1(0.0);
		//ref.searchByCommisson2(0.0);
		//ref.searchByCommisson3(0.0);
		
		//ref.employeesWithoutManager(0);
		
		//ref.MaximumSalary(0);
		ref.secondMaxSalary(0);
		}
}
