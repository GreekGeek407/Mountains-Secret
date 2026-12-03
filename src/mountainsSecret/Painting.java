package mountainsSecret;

public class Painting extends Item {
	
	private boolean mirrorUsed;
	
	public Painting() {
		super("painting", true);
		mirrorUsed = false;
	}
	
	public void useMirror() {
		mirrorUsed = true;
	}
	@Override
	public void look() {
		if (mirrorUsed) {
			Game.print("Since you used the mirror, the sunbeam is now focused on the "
					+ "painted sun on the rock wall, which shines and illuminates the whole mural.");
		}
		else {
			Game.print("The painting is a gorgeous mural taking up the whole wall. "
					+ "It appears to honor the celestial bodies, with the sun, moon, "
					+ "and stars rendered in painstaking detail. Looking closely, you "
					+ "notice that the sun appears to have been painted with some kind of "
					+ "reflective material.");
		}
	}

}
