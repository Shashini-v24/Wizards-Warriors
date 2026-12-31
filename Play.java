package wizardAndWarrior;

public class Play {
	
	
	public static void main(String args[]) {
		Warrior warrior = new Warrior();
		System.out.println(warrior.toString());
		
		
		Wizard wizard = new Wizard();
		
//		System.out.println(wizard.isVulnerable());
//		System.out.println(warrior.isVulnerable());
		
		System.out.println(warrior.getDamagePoints(wizard));
		
//		System.out.println(wizard.getDamagePoints(warrior));
		
		
		wizard.preparedSpell();
		
		System.out.println(wizard.isVulnerable());
		
//		wizard.preparedSpell();
		
		
		System.out.println(wizard.getDamagePoints(warrior));
	}
}
