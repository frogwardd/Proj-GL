package avant;

public class Penalite {
	public int calculPenalite(String type, int retard) {
		if(type == "JOURNALIER") {
			return 20 * retard;
		}
		if(type == "FORFAIT") {
			return 200;
		}
		if(type == "PLAFONNE") {
			return Math.min(retard * 20, 400);
		}
		return 0;
	}
}
