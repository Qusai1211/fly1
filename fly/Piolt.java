package fly;

public class Piolt extends Staff {
	 private String licenseNO;
	 
	///////set and get
	public String getLicenseNO() {
		return licenseNO;
	}
	 public void setLicenseNO(String licenseNO) {
		 if(!licenseNO.isEmpty()) {
			 
				System.out.println(" licenseNO ");
				 this.licenseNO = licenseNO;
			}else { System.out.println(" write licenseNO please ");
			
			}
		 this.licenseNO = licenseNO;
	 }
	 
	 
	 ////////constructor
	 ///
	 ///
	 ///
	 
	public Piolt(int salary) {
		super(salary);
		
	}
	public Piolt(int salary, String licenseNO) {
		super(salary);
		this.licenseNO = licenseNO;
	}
	///////
	///
	///
	@Override
	 public void work() {
		System.out.println("Pilot is flying the aircraft ");
	}

}
