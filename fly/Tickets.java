package fly;

public class Tickets {
    private String ticketNo;
    private int seatNo;
    private Flight flight;
    private double price;
	public String getTicketNo() {
		return ticketNo;
	}
	public void setTicketNo(String ticketNo) {
		this.ticketNo = ticketNo;
	}
	public int getSeatNo() {
		return seatNo;
	}
	public void setSeatNo(int seatNo) {
		this.seatNo = seatNo;
	}
	public Flight getFlight() {
		return flight;
	}
	public void setFlight(Flight flight) {
		this.flight = flight;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public void Ticket(String ticketNo, int seatNo, Flight flight, double price) {
		
		this.ticketNo = ticketNo;
		this.seatNo = seatNo;
		this.flight = flight;
		this.price = price;
	}
	public Tickets() {
		super();
		
	}
	

}
