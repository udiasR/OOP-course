package practice2;
import java.util.Scanner;

public class Time implements Comparable<Time>{
	int hour;
	int minute;
	int second;
	
	public Time(int ph, int pm, int ps){
		hour = ph;
		minute = pm;
		second = ps;
	}
	
	public String toUniversal() {
		String res = "";
		if(hour < 10) {
			res+='0';
			res+=hour;
		}else {
			res+=hour;
		}
		res+=':';
		if(minute < 10) {
			res+='0';
			res+=minute;
		}else {
			res+=minute;
		}
		res+=':';
		if(second < 10) {
			res+='0';
			res+=second;
		}else {
			res+=second;
		}
		return res;
	}
	
	
	public String toStandard() {
	    String res = "";

	    int h = hour % 12;
	    if (h == 0) {
	        h = 12;
	    }

	    res += h + ":";

	    if (minute < 10) res += "0";
	    res += minute + ":";

	    if (second < 10) res += "0";
	    res += second;

	    if (hour < 12) {
	        res += " AM";
	    } else {
	        res += " PM";
	    }

	    return res;
	}

	
	public void add(Time x) {
		hour+=x.hour;
		minute+=x.minute;
		second+=x.second;
		
		
	}
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		a %=24; b%=60; c%=60;
		sc.close();
		
		Time t = new Time(a,b,c);
		System.out.println(t.toUniversal());
		System.out.println(t.toStandard());
		Time t2 = new Time(4,24,33);
		t.add(t2);
		System.out.println(t.toStandard());
		
		
	}

	public int compareTo(Time other) {
		return (this.hour * 60 + this.minute) - (other.hour * 60 + other.minute);
	}
	
	

}
