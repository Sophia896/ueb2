package h1;

public class H1_Main {

	public static void main(String[] args) {
		double guthaben = 345.4, monEingang = 56.66;
		int rating= -2;
		boolean warnhinweis, negativ;
		
		if (guthaben < 0) {
			negativ = true;
		}else {
			negativ = false;
		}
		if (guthaben > 0 ) {
			rating += 3;
		} else if (guthaben == 0) {
			rating += 2;
		} else {
			if (Math.abs(monEingang) >= Math.abs(guthaben)) {
				rating += 1;
			} else {
				rating -= 1;
				
			}
		
		}
		if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0) {
			warnhinweis = true;
		} else { 
			warnhinweis = false;
		}
		System.out.println("Guthaben " + guthaben);
		System.out.println("MonEingang " + monEingang);
		System.out.println("Rating " + rating);
		System.out.println("Warnhinweis " + warnhinweis);
		System.out.println("Nagativ " + negativ);
		
	}
}
