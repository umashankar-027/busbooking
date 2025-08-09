package busbooking;

public class bus {
	private int Busno;
	private boolean ac;
	private int capacity;
	
	bus(int no,boolean ac,int cap){
		this.Busno = no;
		this.ac= ac;
		this.capacity= cap;
	}
	public int getBusNo() {
		return Busno;
	}
	public boolean isAc() {
		return ac;
	}
	public int getCapacity() {
		return capacity;
	}
	public void setCapacity() {
		capacity = cap;
	}
	public void setAc() {
		ac = val;
	}
	public void displayBusInfo() {
		System.out.println("Bus.No: "+ Busno + " Ac: "+ ac +"Total Capacity: "+capacity );
	}

}
