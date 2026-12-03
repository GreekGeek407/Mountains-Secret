package mountainsSecret;

public class Engraving extends Item {
	
	private boolean antechamberOpened;
	
	public Engraving() {
		super("engraving", true);
		antechamberOpened = false;
	}
	
	@Override
	public void read() {
		Game.print("The text reads: \"When one with a Druid's blessing reads this, "
				+ "the way will open.\"");
		if (antechamberOpened)
			Game.print("Having been blessed by the old woman, you see the way is open.");
		else {
			if (Game.isBlessed()) {
				Game.print("You realize that with the blessing of the woman, a suriving Druid, "
						+ "the way should open to you. As you think that, the stone bearing the "
						+ "engraving slides back, revealing a hole with a steep stone ladder "
						+ "leading down into the rock.");
				Game.getCurrentRoom().getExit(5).setLocked(false);
				Game.getCurrentRoom().updateDescription();
				antechamberOpened = true;
			}
		}
	}

}
