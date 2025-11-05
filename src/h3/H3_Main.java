package h3;

public class H3_Main {

	public static void main(String[] args) {
		int max, fix, wartend, frei;
		max = 345;
		fix = 344;
		wartend = 33;
		frei = max - fix;
		boolean istVoll;
		
		
		if (frei > 0) {
			if ( wartend <= frei) {
			fix = fix + wartend;
			wartend = 0;
			} else { 
				fix = fix + frei;
				wartend = wartend - frei; }
		}
	
			
		if (fix == max) {
			istVoll = true; 
		} else { istVoll = false;
		}
	
			System.out.println("Maximalplätze: " + max);
			System.out.println("Fixplätze: " + fix);
			System.out.println("Warteliste: " + wartend);
			System.out.println("Ist Voll: " + istVoll);
		

		
		
		

	}
}

