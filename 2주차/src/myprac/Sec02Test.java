package myprac;

public class Sec02Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		float v0 = 3;
		float a = 5;
		float v = 0;
		float S = 0;
		float t = 10;
		
		v = v0 + a*t;
		S =  (float) (v0*t + 0.5*a*t*t);
		System.out.println("v = v0 + a*t = " +  v);
		System.out.println("S =  v0*t + 0.5*a*t^2 =" +  S);
	}

}
