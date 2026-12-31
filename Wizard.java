package wizardAndWarrior;

public class Wizard extends Fighter{
	
	
	boolean spellPrepared = false;
	
	@Override
	public String toString() {
		return "Fighter is a Wizard" ;
	}
	
	void preparedSpell() {
		spellPrepared=true;
	}
	
	@Override
	public boolean isVulnerable() {
		if (spellPrepared) {
			return false;
		}else {
			return true;
		}
	}
	
	@Override
	int getDamagePoints(Fighter fighter) {
		if (spellPrepared) {
			return 12;
		}
		else {
			return 3;
		}
	}
	
}
