package fly;

abstract public class Staff extends Person {
	 private int salary;
	
	
	public int getSalary() {
		return salary;
	}


	public void setSalary(int salary) {
		if(salary>0) {
			System.out.println("salary  ");
		}else { System.out.println(" number  ");
		this.salary = salary;
		}
	}
	
	public Staff(int salary) {
		super();
		this.salary = salary;
	}


	abstract public void work();

	@Override
	public void displayInfo() {
		
	}
}
