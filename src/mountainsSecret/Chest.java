package mountainsSecret;

import javax.swing.JOptionPane;

public class Chest extends Item {
	
	private boolean open;
	private boolean hasOpened;
	private final String riddle;
	
	public Chest() {
		super("chest", true);
		open = false;
		hasOpened = false;
		riddle = "I have banks but no money, beds but no bedding, and a mouth but no stomach. What am I?";
	}
	
	@Override
	public void read() {
		Game.print("The carving on the chest reads, \"" + riddle + "\"");
	}

	@Override
	public void open() {
		if (!open) {
			if (!hasOpened) {
				String answer = JOptionPane.showInputDialog(null, riddle);
				if (answer.toLowerCase().equals("river")) {
					Game.print("You lift the lid and open the chest! Inside, you "
						+ "see a beautiful emerald in the shape of a flower.");
					Game.getCurrentRoom().addItem(new Emerald());
					hasOpened = true;
					open = true;
				}
				else
					Game.print("The lid remains closed. Looks like that wasn't it.");
				
			}
			else {
				Game.print("You open the chest again, but nothing else has appeared inside.");
				open = true;
			}
		}
		else
			Game.print("The chest is already open!");
	}
	
	@Override
	public void close() {
		if (open) {
			Game.print("You close the chest with a thud.");
			open = false;
		}
		else
			Game.print("The chest is already closed!");
	}

}
