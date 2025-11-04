package h2;

public class H2_Main {

	public static void main(String[] args) {
	int jahr= 1111;
			boolean schalt;
			if (jahr % 4 != 0) {
				schalt = false;
			} else if (jahr % 100 != 0) {
				schalt = true;
			} else if (jahr % 400 == 0) {
				schalt= true;
			} else { 
				schalt = false;
			}
				
				
			if (schalt == true) {
				System.out.println(jahr + " ist ein Schaltjahr");
			} else { 
				System.out.println(jahr + " ist kein Schaltjahr");
			}
	}

}
