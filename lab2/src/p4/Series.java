package p4;

public class Series extends Circuit {

    private Circuit c1, c2;
    private double potentialDifference;

    public Series(Circuit c1, Circuit c2) {
        this.c1 = c1;
        this.c2 = c2;
    }

    @Override
    public double getResistance() {
        return c1.getResistance() + c2.getResistance();
    }

    @Override
    public double getPotentialDiff() {
        return potentialDifference;
    }

    @Override
    public void applyPotentialDiff(double V) { 
        potentialDifference = V;

        double R1 = c1.getResistance();
        double R2 = c2.getResistance();
        double R = getResistance();

        if (R == 0) return;

        double current = V / R;

     // Voltage division: V1 = I*R1, V2 = I*R2
        c1.applyPotentialDiff(current * R1);
        c2.applyPotentialDiff(current * R2);
    }
}
