package avant;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprunt {
	private LocalDate dateRetourPrevue;
	
	
	public Emprunt (LocalDate dateEmprunt) {
		dateRetourPrevue = dateEmprunt.plusDays(15);
	}
	
	public int Retard (LocalDate dateRetour) {
		return (int) Math.max(0, ChronoUnit.DAYS.between(dateRetourPrevue, dateRetour));
	}
}
