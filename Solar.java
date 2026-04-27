public class Solar extends PowerPlant{

	public Solar(int power) {
		super(power);
	}

	public double CO2Output() {
		return 0;
	}

	public boolean isRenewable() {
		return true;
	}

}
