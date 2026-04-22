package p4;

public class Resistor extends Circuit {
	
	private double R;
	private double potentialDiff;//stores the voltage across this resistor.
	
	Resistor(double x){
		this.R = x;
	}

	@Override
	public double getResistance() {
		return R;
	}

	@Override
	public double getPotentialDiff() {
		return this.potentialDiff;
	}

	@Override
	public void applyPotentialDiff(double V) {
		this.potentialDiff = V;
		
	}

}
