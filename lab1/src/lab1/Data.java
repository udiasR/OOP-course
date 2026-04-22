package lab1;


public class Data {
	private int i;
	private double cnt;
	private double mx;
	
	Data(){
		i = 0;
		cnt = 0;
		mx = 0;
	}
	
	public void add(int x) {
		if(x > mx)mx = x;
		cnt+=x;
		i++;
	}
	
	public double avg() {
		return cnt/i;
	}
	
	public double mx() {
		return mx;
	}
}


