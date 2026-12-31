package wizardAndWarrior;

public class Warrior extends Fighter{
	
	
//	boolean isVulnerable;
	
	@Override
	public String toString() {
		return "Fighter is a Warrior" ;
	}
	
	@Override
	public boolean isVulnerable() {
		return false;
	}
	
	int getDamagePoints(Fighter fighter) {
		if (fighter.isVulnerable()) {
			return 10;
		}
		else {
			return 6;
		}
	}
	
	
	
}
