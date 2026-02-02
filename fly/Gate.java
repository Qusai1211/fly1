package fly;

public class Gate {
    private String gateNo;
    private boolean isOpen;
	public String getGateNo() {
		return gateNo;
	}
	public void setGateNo(String gateNo) {
		if(!gateNo.isEmpty()) {
		this.gateNo = gateNo;
		}
	}
	public boolean isOpen() {
		return isOpen;
	}
	public void setOpen(boolean isOpen) {
		this.isOpen = isOpen;
	}
	
	/////////constructor
	///
	/// 
	public Gate(String gateNo, boolean isOpen) {
		super();
		this.gateNo = gateNo;
		this.isOpen = isOpen;
	}
	public Gate() {
		super();
		
	}
	
	


}
