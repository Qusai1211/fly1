	package fly;
	
	public class Flight<Passenger> {
		private String flightNo;
		private String from;
		private String to;
		private int capacity;
		private Passsenger[] Passsenger = new Passsenger[300];
	/////////////////////////////////
	///
	///Constructor
		public Flight(String flightNo, String from, String to, int capacity, Passsenger[] passsenger) {
			super();
			this.flightNo = flightNo;
			this.from = from;
			this.to = to;
			this.capacity = capacity;
			Passsenger = passsenger;
		}
	
		public Flight() {
			super();
			// TODO Auto-generated constructor stub
		}
		
		
		
	/////////////////////////////////////////////////////////////
	///
	///set and get 
		public String getFlightNo() {
			return flightNo;
		}
	
		public void setFlightNo(String flightNo) {
	
			if (!flightNo.isEmpty()) {
				System.out.println(" flightNo ");
				this.flightNo = flightNo;
			} else {
				System.out.println("insert flitghtNo  ");
			}
		}
	
		
		
		public String getFrom() {
			return from;
		}
	
		public void setFrom(String from) {
			if (!from.isEmpty()) {
				System.out.println(" from ");
				this.from = from;
			} else {
				System.out.println(" insert from ");
			}
		}
	
		
		
		
		public String getTo() {
			return to;
		}
	
		public void setTo(String to) {
			if (!to.isEmpty() && !to.equalsIgnoreCase(from)) {
				System.out.println(" to ");
				this.to = to;
			} else {
				System.out.println(" insert to ");
			}
	
		}
	
		public int getCapacity() {
			return capacity;
		}
	
		public void setCapacity(int capacity) {
			this.capacity = capacity;
		}
	
		
		
		/////////////////////////////
		///
		///لا يسمح بالتجاوز ونسجيل ملاتين 
		public Passsenger[] getPasssenger() {
			return Passsenger;
		}
	
		public void setPasssenger(Passsenger[] passsenger) {
			Passsenger = passsenger;
		}
	
		public boolean addPassenger(Passsenger p) {
			if (capacity < 300) {
				for (int i = 0; i < Passsenger.length; i++) {
					if (p.getPassportNo().equals(Passsenger[i].getPassportNo())) {
						
					}
					Passsenger[i] = p;
					capacity++;
					return true;
				}
	
			}
			return false;
		}
	}
