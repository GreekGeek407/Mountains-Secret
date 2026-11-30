package mountainsSecret;

import javax.swing.JOptionPane;

public class NPC {
	
	private String name;
	private int dialogState;
	
	public NPC(String n) {
		name = n;
		dialogState = 1;
	}

	public String getName() {
		return name;
	}
	
	public int getDialogState() {
		return dialogState;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public void setDialogState(int state) {
		dialogState = state;
	}
	
	public void say(String dialog) {
		Game.print(name.toUpperCase() + "\n" + dialog);
	}
	
	public void talk() {
		Game.print("You can't talk to " + name + ".");
	}
	
	public int getResponse(String[] choices) {
		for (int i = 0; i < choices.length; i++) {
			Game.print((i + 1) + ") " + choices[i] + "\n");
		}
		String input = JOptionPane.showInputDialog(null, "Choose an option: ");
		return Integer.parseInt(input);	
	}
	
	public void give(Item i) {
		Game.print(name + " has no use for the " + i.getName() + ".");
	}
	
}
