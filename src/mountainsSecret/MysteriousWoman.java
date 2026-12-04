package mountainsSecret;

public class MysteriousWoman extends NPC {
	
	private boolean blessingGiven;
	
	public MysteriousWoman() {
		super("mysterious woman");
		blessingGiven = false;
	}
	
	public void giveBlessing() {
		if (!blessingGiven) {
			Game.blessPlayer();
			blessingGiven = true;
		}
	}
	
	@Override
	public void talk() {
		switch (getDialogState()) {
		case 1:
			conversation1();
			break;
		case 2:
			conversation2();
			break;
		case 3:
			conversation3();
			break;
		case 4:
			conversation4();
			break;
		case 5:
			conversation5();
			break;
		case 6:
			conversation6();
			break;
		case 7:
			conversation7();
			break;
		case 8:
			conversation8();
			break;
		case 9:
			conversation9();
			break;
		case 10:
			conversation10();
			break;
		case 11:
			conversation11();
			break;
		case 12:
			conversation12();
			break;
		case 13:
			conversation13();
			break;
		case 14:
			conversation14();
			break;
		case 15:
			conversation15();
			break;
		case 16:
			conversation16();
			break;
		case 17:
			conversation17();
			break;
		case 18:
			conversation18();
			break;
		case 19:
			conversation19();
			break;
		case 20:
			conversation20();
			break;
		case 21:
			conversation21();
			break;
		}
	}

	public void conversation1() {
		say("Well met, traveler. Might I ask what you're searching for so intently?");
		String[] responses = { "Was something discovered around here recently?", "Get out of my way!", "Who are you??", };
		int choice = getResponse(responses);
		switch (choice) {
		case 1:
			say("Discovered is not the word I'd use- unearthed, maybe, or disturbed. Why do you ask?");
			setDialogState(2);
			break;
		case 2:
			say("Get out of your way? My friend, I am but one woman. What do you think I'm stopping you from doing?");
			setDialogState(7);
			break;
		case 3:
			say("No one of consequence. Not anymore, anyway.");
			setDialogState(12);
			break;
		default:
			say("Your speech baffles me.");
		}
	}

	public void conversation2() {
		say("What do you hope to gain from this so-called discovery?");
		String[] responses = { "Adventure!", "Fame and fortune!", "Nothing, really.", };
		int choice = getResponse(responses);
		switch (choice) {
		case 1:
			say("Ah, an explorer, then, or else an adrenaline chaser. What makes you search for adventure here?");
			setDialogState(3);
			break;
		case 2:
			say("How disappointing. I would advise you to search for something a bit less selfish.");
			setDialogState(4);
			break;
		case 3:
			say("Nothing? Then why are you here?");
			setDialogState(18);
			break;
		default:
			say("Your speech baffles me.");
		}
	}

	public void conversation3() {
		say("Why do you seek adventure?");
		String[] responses = { "For the glory of it!", "To find something new!", "For the experience itself!", };
		int choice = getResponse(responses);
		switch (choice) {
		case 1:
			say("You'll find nothing glorious here, I'm afraid. Maybe rethink your goals and come back?");
			setDialogState(2);
			break;
		case 2:
			say("The search for knowledge is a noble pursuit indeed.");
			setDialogState(5);
			break;
		case 3:
			say("The experience of adventuring? So you wish to truly fend for yourself.");
			setDialogState(20);
			break;
		default:
			say("Your speech baffles me.");
		}
	}

	public void conversation4() {
		say("Have you come up with a better reason to be searching this place?");
		String[] responses = { "I want to learn something new.", "I just want to experience adventure.",
				"Nope, I just want fame and fortune!", };
		int choice = getResponse(responses);
		switch (choice) {
		case 1:
			say("A scholarly mission, then. Perhaps the pursuit of knowledge will benefit you.");
			setDialogState(5);
			break;
		case 2:
			say("To experience adventure would do you some good, I think. It does not lack danger, however.");
			setDialogState(20);
			break;
		case 3:
			say("Keep thinking. I know there's a better answer in there somewhere.");
			setDialogState(4);
			break;
		default:
			say("Your speech baffles me.");
		}
	}

	public void conversation5() {
		say("So it is education you seek. I must warn you, the knowledge you could gain if you press on is not for the faint of heart.");
		String[] responses = { "I can handle it!", "Maybe not...", };
		int choice = getResponse(responses);
		switch (choice) {
		case 1:
			say("I hope that is the case. You have my blessing to continue your search.");
			setDialogState(6);
			giveBlessing();
			break;
		case 2:
			say("I understand. We are not all equipped to carry the weight of the past.");
			setDialogState(5);
			break;
		default:
			say("Your speech baffles me.");
		}
	}

	public void conversation6() {
		say("You have been blessed. Continue on in your quest for knowledge.");
	}

	public void conversation7() {
		say("What do you believe I'm \"in the way\" of?");
		String[] responses = {
		"Treasure!",
		"Secrets!",
		};
	int choice = getResponse(responses);
	switch(choice) {
	case 1:
		say("So you would waylay an old woman in search of riches. Shameful.");
		setDialogState(8);
		break;
	case 2:
		say("You think I am concealing answers from you? I admit, I could get fired up searching for knowledge in my day. Tell me more.");
		setDialogState(9);
		break;
	default:
		say("Your speech baffles me.");
	}
	}

	public void conversation8() {
		say("Have you come to apologize?");
		String[] responses = { "I'm sorry you feel offended.", "I'm sorry I was rude to you.", };
		int choice = getResponse(responses);
		switch (choice) {
		case 1:
			say("For heaven's sake, I know you can do better than that.");
			setDialogState(8);
			break;
		case 2:
			say("Hm, a genuine apology is rare these days. ");
			setDialogState(19);
			break;
		default:
			say("Your speech baffles me.");
		}
	}

	public void conversation9() {
		say("What do you think I know that I'm hiding from you?");
		String[] responses = { "Nature's beauty?", "A rare ore deposit?", "Secrets about your dating life?", };
		int choice = getResponse(responses);
		switch (choice) {
		case 1:
			say("Indeed, although you may know more about that than you think.");
			setDialogState(10);
			break;
		case 2:
			say("So it comes back to money after all. What a shame.");
			setDialogState(8);
			break;
		case 3:
			say("I'm not honoring that with a response.");
			setDialogState(9);
			break;
		default:
			say("Your speech baffles me.");
		}
	}

	public void conversation10() {
		say("Do you truly have what it takes to learn more about the beauty of nature?");
		String[] responses = { "I do.", "Maybe not.", };
		int choice = getResponse(responses);
		switch (choice) {
		case 1:
			say("Then you may continue with my blessing.");
			setDialogState(11);
			giveBlessing();
			break;
		case 2:
			say("Understandable, not everyone does. Come back when you're ready.");
			setDialogState(10);
			break;
		default:
			say("Your speech baffles me.");
		}
	}

	public void conversation11() {
		say("You have been blessed. Continue your search for the wonders of nature.");
	}

	public void conversation12() {
		say("Do you truly wish to know more about me?");
		String[] responses = { "Who did you used to be?", "What are you doing here now?", "Sorry, not really.", };
		int choice = getResponse(responses);
		switch (choice) {
		case 1:
			say("I doubt this means anything to you now, but there was a time when I was a Druid.");
			setDialogState(13);
			break;
		case 2:
			say("Acting as a guard, or maybe a watcher is more accurate.");
			setDialogState(15);
			break;
		case 3:
			say("That's alright.");
			setDialogState(1);
			break;
		default:
			say("Your speech baffles me.");
		}
	}

	public void conversation13() {
		say("The Druids were nature's keepers until their home was bought out and razed by some electronics developer. Would you honor our legacy?");
		String[] responses = { "I would.", "Sounds pretty tough...", };
		int choice = getResponse(responses);
		switch (choice) {
		case 1:
			say("Then you have my blessing to continue and learn of the glory of my people.");
			setDialogState(14);
			giveBlessing();
			break;
		case 2:
			say("Indeed it is. I do not ask you to sit through my sorry tale if you do not wish it.");
			setDialogState(12);
			break;
		default:
			say("Your speech baffles me.");
		}
	}

	public void conversation14() {
		say("You have been blessed. Continue your search, and keep the Druids in your heart.");
	}

	public void conversation15() {
		say("Whether I am a guard, a watcher, or just an old woman, I am far from what I used to be.");
		String[] responses = { "A guard of what?", "And what did you used to be?", };
		int choice = getResponse(responses);
		switch (choice) {
		case 1:
			say("Though it pales in comparison to its glory days, a sacred space honoring the beauty of the earth is buried here.");
			setDialogState(16);
			break;
		case 2:
			say("I used to be one of the people known as the Druids.");
			setDialogState(13);
			break;
		default:
			say("Your speech baffles me.");
		}
	}

	public void conversation16() {
		say("My people created a space where natural things can forever earn the respect they deserve. If you are to continue, you must swear to uphold these ideals.");
		String[] responses = { "I swear.", "Well...", };
		int choice = getResponse(responses);
		switch (choice) {
		case 1:
			say("Then you have my blessing to continue on to behold the glory of the earth.");
			setDialogState(17);
			giveBlessing();
			break;
		case 2:
			say("That's alright. It is a heavy responsibility.");
			setDialogState(12);
			break;
		default:
			say("Your speech baffles me.");
		}
	}

	public void conversation17() {
		say("You have been blessed. Continue your journey, and be sure to appreciate the natural wonders.");
	}

	public void conversation18() {
		say("If you truly seek nothing, you would not have come all this way...");
		String[] responses = { "I just want to discover something for the sake of it.", "I had nothing better to do.",
				"I don't need to explain myself to you!", };
		int choice = getResponse(responses);
		switch (choice) {
		case 1:
			say("Interesting. You sound not unlike my old people, the Druids.");
			setDialogState(13);
			break;
		case 2:
			say("Surely that is not the case. Search yourself and figure out what it is you really want.");
			setDialogState(4);
			break;
		case 3:
			say("How rude. I was here first, you know.");
			setDialogState(8);
			break;
		default:
			say("Your speech baffles me.");
		}
	}

	public void conversation19() {
		say("Your apology is accepted. What do you plan to do moving forward?");
		String[] responses = { "Search for adventure.", "Search for answers about the past.", "Search for beauty.", };
		int choice = getResponse(responses);
		switch (choice) {
		case 1:
			say("Adventure, hm? Keep talking.");
			setDialogState(3);
			break;
		case 2:
			say("I can help you with that, though I should warn you my past is not so pleasant.");
			setDialogState(12);
			break;
		case 3:
			say("Ah yes, an answer befitting of my people. I need to be sure you are committed, though.");
			setDialogState(10);
			break;
		default:
			say("Your speech baffles me.");
		}
	}

	public void conversation20() {
		say("True adventure is a noble goal, though scarier than some realize. Do you swear to only adventure for the sake of the journey?");
		String[] responses = { "I do.", "Hold on a second...", };
		int choice = getResponse(responses);
		switch (choice) {
		case 1:
			say("Then you have my blessing to continue on your journey, which needs no destination.");
			setDialogState(21);
			giveBlessing();
			break;
		case 2:
			say("Of course, take your time. It is intimidating to be on one's own.");
			setDialogState(3);
			break;
		default:
			say("Your speech baffles me.");
		}
	}

	public void conversation21() {
		say("You have been blessed. Continue to journey for the journey itself.");
	}
}