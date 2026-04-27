public class Coal extends PowerPlant{

	private static final double CO2_PER_KW = 2.26;
	
	public Coal(int power) {
		super(power);
	}

	public double CO2Output() {
		return (CO2_PER_KW * getPower());
	}

	public boolean isRenewable() {
		return false;
	}

}
