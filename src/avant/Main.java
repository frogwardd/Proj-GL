package avant;

import java.time.LocalDate;

public class Main {

	public static void main(String[] args) {
		Emprunt e = new Emprunt(LocalDate.of(2026, 12, 1));
		int jours = e.Retard(LocalDate.of(2026, 12, 18));
		Penalite p = new Penalite();
		
		System.out.println("Jours de retard: " + jours+" DA");
		System.out.println("Penalite: " + p.calculPenalite("JOURNALIER",jours)+" DA");
		System.out.println("Erreur de frappe: " + p.calculPenalite("JOURNALIERE",jours)+" DA");
	}

}
