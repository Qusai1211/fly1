package fly;

public class GroundAgent extends Staff{
	
	private String shift;
	
	
	//////////////constructor
	///
	///
	///
	public GroundAgent(int salary, String shift) {
		super(salary);
		this.shift = shift;
	}

	public GroundAgent(int salary) {
		super(salary);
		
	}
	

	///////////////set and get
	///
	
	public String getShift() {
		return shift;
	}

	public void setShift(String shift) {
	if(shift.equalsIgnoreCase("Evening")||shift.equalsIgnoreCase("Morning")) {
		System.out.println(" Time ");
	}
	}



	

	@Override
	public void work() {
		System.out.println("Ground agent is handling boarding ");
	}

	
	
}
