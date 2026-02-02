package fly;

import java.util.jar.Attributes.Name;

public class Passsenger extends Person {
	private String passportNo;
	private String Ticket;
	
	
	///////////////
	///
	///Array
	Tickets[]strTickets=new  Tickets[5];
	public String getPassportNo() {
		return passportNo;
	}
	///////////////
	///
	//AddTicket
    public boolean addTicket(Tickets t) {
    	for(int i=0;i<Ticket.length();i++) {
    		if(t.equals(strTickets[i].getTicketNo())) {
    			return false;
    		}
    		
    		strTickets[i]=t;
    		return true;
    	}
    	return false;
    	
    }
    /////
    ///
    ///constructor
     
	public Passsenger() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Passsenger(String passportNo, String ticket, Tickets[] strTickets) {
		super();
		this.passportNo = passportNo;
		Ticket = ticket;
		this.strTickets = strTickets;
	}

/////////////////////////////////
///
///set and get
	public void setPassportNo(String passportNo) {
		if(!passportNo.isEmpty()) {
			System.out.println(" passportNo "+passportNo);
		this.passportNo = passportNo;
		}else{System.out.println(" write please passportNo ");
			
		}
	}

	
	public String getTicket() {
		return Ticket;
	}
	public void setTicket(String ticket) {
		Ticket = ticket;
	}
	
	/////////////////////
	///
	///methods
	public void addticket() {
		
	}

	@Override
	public void displayInfo() {
		System.out.println("  passportNo "+passportNo);
		System.out.println("  Name "+getName());
		System.out.println(" ID "+getId());
	}

}
