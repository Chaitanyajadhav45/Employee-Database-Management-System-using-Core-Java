package SqlArray1;

import java.util.Arrays;

public class EmployeeDB {
	
	private String user ;
	
	private String pass ;
	
	private boolean connect ;
	
	private Employee [] db = new Employee[10] ;
	
	private int count = 0 ;
	
	private int index = 0 ;
	
	private EmployeeDB()  
	{
		
	}
	public EmployeeDB(String user , String pass)
	{
		super();
		this.user = user ;
		this.pass = pass ;
	}
	
	public void login(String user , String pass)
	{
		if (this.user.equals(user) && this.pass.equals(pass)) {
			
			connect = true ;
			
			System.out.println("Database connected !!");
		}
		else
		{
			System.out.println("Could not resolve the connect identifier specified");
		}
	}

	public boolean addEmployee(String name , int empid , int deptNo , int managerNo , String job , String hireDate , double sal , double comm )
	{
		if (connect && count < 0.75*db.length) {
			
			db[index] = new Employee(name, empid, deptNo, managerNo, hireDate, sal, comm, job);
			
			count ++;
			index ++;
			
			//System.out.println(name+" Employee Added");
			return true ;
		}
		else if (connect)
		{
			Employee [] temp = new Employee [db.length*2] ;
			
			for (int i = 0; i < db.length; i++) {
				temp[i] = db[i] ;	
			}
			db = temp ;
			db[index] = new Employee(name, empid, deptNo, managerNo, hireDate, sal, comm, job) ;
			
			count ++ ;
			index ++ ;
			
			//System.out.println(name+" Employee Added !!");
			return true ;
		}
		else
		{
			System.out.println("Could not resolve the connect identifier specified");
			return false ;
		}
	}
		
		public void showDb()
		{
			if(connect)
			{
				for (int i = 0; i < count; i++) {
					
				System.out.println(db[i]);
				}
			}
			else
			{
				System.out.println("could not resolve the connect identifire specified");
			}
		}
		
		public void searchByJob(String job)
		{
			if (connect) {
				for (int i = 0; i < count; i++) {
					if (db[i].job.equalsIgnoreCase(job)) {
						System.out.println(db[i]);
					}
				}
			}
		}
		public void searchByDeptNo(int deptNo)
		{
			if (connect) {
				
				for (int i = 0; i < count; i++) {
					
					if (db[i].deptNo==deptNo) {
						System.out.println(db[i]);
						
					}
					
				}
				
		}
			
	}
		public void searchBySal1(int sal)
		{
			if (connect) {
				
				for (int i = 0; i < count; i++) {
					
					if (db[i].sal==800) {
						
						System.out.println(db[i]);
						
					}
				}
			}
		}
		public void searchBySal2(int sal)
		{
			if (connect) {
				
				for (int i = 0; i < count; i++) {
					
					if (db[i].sal<2000) {
						
						System.out.println(db[i]);
						
					}
				}
			}
		}
		public void searchBySal3(int sal)
		{
			if (connect) {
				
				for (int i = 0; i < count; i++) {
					
					if (db[i].sal>2000) {
						
						System.out.println(db[i]);
						
					}
				}
			}
		}
		
		public void searchByEmployeeWorkingUnderManager( String job)
		{
			if (connect) {
				for (int i = 0; i < count; i++) {
					if(db[i].job!="Manager" && db[i].job!="President" )
					{
						System.out.println(db[i]);
					}
				}
			}
		}
		
		public void searchByCommisson1(double comm)
		{
			if(connect)
			{
				for (int i = 0; i < count; i++) {
					if (db[i].comm==1000) {
						System.out.println(db[i]);
					}
					
				}
			}
		}
		public void searchByCommisson2(double comm)
		{
			if(connect)
			{
				for (int i = 0; i < count; i++) {
					if (db[i].comm<1000 && db[i].comm!=0) {
						System.out.println(db[i]);
					}
					
				}
			}
		}
		public void searchByCommisson3(double comm)
		{
			if(connect)
			{
				for (int i = 0; i < count; i++) {
					if (db[i].comm>1000) {
						System.out.println(db[i]);
					}
					
				}
			}
		}
		public void employeesWithoutManager(int managerNo)
		{
			
			if (connect) {
				for (int i = 0; i < count; i++) {
					if (db[i].managerNo<0) {
						System.out.println(db[i]);
						
					}
				}
			}
		}
		public void MaximumSalary(double sal)
		{	
			if (connect) 
			{
			double max = Integer.MIN_VALUE;
			int i;
			for (i = 0; i < count; i++) {
				if (db[i].sal>max) {
					max=db[i].sal;
				}
			}
			for (int j = 0; j < count; j++) {
				if (db[j].sal==max) {
					System.out.println(db[j]);
				}
			}
			}
			
		}
		
		public void secondMaxSalary(double sal)
		{
			if (connect) {
				double max=0;	
				double secMax=0;
				for (int i = 0; i < count; i++) {
					if (db[i].sal>max) {
						secMax=max;
						max=db[i].sal;
					}
					else if(db[i].sal>secMax && db[i].sal!=max ) {
						secMax=db[i].sal;
					}
				}
				
				for (int i = 0; i < count; i++) {
					if (db[i].sal==secMax) {
						System.out.println(db[i]);
					}
				}
			}
		}
		
		public void sortBy(String attri)
		{
			
		}
}
