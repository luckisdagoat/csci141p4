public abstract class PowerPlant {

	private int power;
	
	public PowerPlant(int power) {
		this.power = power;
	}
	
	public String toString() {
		return(getClass().getName() + " power plant with " + String.valueOf(power) + " kW");
	}
	
	public int getPower() {
		return power;
	}
	
	public abstract double CO2Output();
	
	public abstract boolean isRenewable();
	
}
