package avant;

public class Penalite {
	public int calculPenalite(int retard) {
		if(retard == 0) {
			return 0;
		}else {
			return 100;
		}
	}
}
