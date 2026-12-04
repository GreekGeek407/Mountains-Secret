package mountainsSecret;

public class Mirror extends Item {
	
	private boolean used;
	
	public Mirror() {
		super("mirror");
		used = false;
	}
	
	@Override
	public void use() {
		if (Game.getCurrentRoom().getName().equals("Outer Cave")) {
			if (!used) {
				Game.print("You carefully angle the mirror and focus a beam of light on "
						+ "the reflective sun in the wall. Suddenly, water comes pouring out of the "
						+ "rock face from the direction of the reflecting pool.");
				used = true;
				Game.rooms.get("Submerged Vault").setLocked(false);
				Game.getCurrentRoom().updateDescription();
				Game.rooms.get("Reflecting Pool").updateDescription();
				Pool p = (Pool) Game.rooms.get("Reflecting Pool").getItem("pool");
				p.drain();
				Painting pa = (Painting) Game.getCurrentRoom().getItem("painting");
				pa.useMirror();
			}
			else
				Game.print("You manipulate the beam of light once again, but nothing new happens.");
		}
		else
			Game.print("You admire your reflection, but you don't think "
					+ "the mirror will be very useful here.");
	}

}
