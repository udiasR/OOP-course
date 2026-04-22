package p4;

public abstract class Circuit {
	
	public abstract double getResistance();
	public abstract double getPotentialDiff();
	public abstract void applyPotentialDiff(double V);
	
	public double getPower() { // P = V^2/R
		double R  = getResistance();
		double V = getPotentialDiff();
		
		if(R == 0)return 0;
		return (V*V)/R;
		
	}
	public double getCurrent() { // I
		double R = getResistance();
		double V = getPotentialDiff();
		if(R ==0)return 0;
		return V/R;
	}
}

