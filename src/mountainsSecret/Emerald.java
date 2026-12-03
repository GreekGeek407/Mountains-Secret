package mountainsSecret;

public class Emerald extends Item {
	
	public Emerald() {
		super("emerald");
	}
	
	@Override
	public void use() {
		Game.winGame();
	}

}
