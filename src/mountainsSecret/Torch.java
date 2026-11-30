package mountainsSecret;

public class Torch extends Item {
	
	private boolean lit;
	private String direction;
	
	public Torch(String dir) {
		super(dir + " torch", true);
		lit = false;
		direction = dir;
	}
	
	@Override
	public boolean isLit() {
		return lit;
	}
	
	@Override
	public boolean uniqueCommand(String command) {
		if (command.equals("light")) {
			light();
			return true;
		}
		else if (command.equals("extinguish")) {
			extinguish();
			return true;
		}
		return false;	
	}
	
	@Override
	public void light() {
		if (!lit) {
			if (Game.getItem("matchbook") != null) {
				Game.print("You use a match to light the " + direction + " torch.");
			lit = true;
			Game.checkTorchPuzzle();
			}
			else
				Game.print("You need something that can make fire to light a torch.");
		}
		else
			Game.print("The " + direction + " torch is already lit.");
	}
	
	@Override
	public void extinguish() {
		if (lit) {
			Game.print("You extinguish the " + direction + " torch.");
			lit = false;
			Game.checkTorchPuzzle();
		}
		else
			Game.print("The " + direction + " torch is already unlit.");
		
	}

}
