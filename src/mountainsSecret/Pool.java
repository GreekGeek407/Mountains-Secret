package mountainsSecret;

public class Pool extends Item {
	
	private boolean hasWater;
	
	public Pool() {
		super("pool", true);
		hasWater = false;
	}
	
	public void drain() {
		hasWater = false;
	}
	
	@Override
	public void look() {
		if (hasWater) {
			Game.print("You look into the reflecting pool and see your own face, clear as crystal. "
				+ "You also notice a point of light reflecting specifically on the north wall, and "
				+ "another on the west.");
		}
		else {
			Game.print("Now that the pool has been drained, all you can see is the damp stone basin "
					+ "and the way downward.");
		}
	}

}
