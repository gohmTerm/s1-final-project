# s1-final-project
Planning document for Benjamin Chen


I want to make Coup, the card game as my final project. 

I need to set up the card effects

Character       Action          Effect                                                              Passives
                Income	        Take 1 coin	
                Foreign Aid	    Take 2 coins	
                Coup	        Pay 7 coins to force a player to lose a character card	
Duke	        Tax	            Take 3 coins	                                                    Block foreign aid
Assassin	    Assassinate	    Pay 3 coins to force a player to lose a character card	
Ambassador	    Exchange	    Take two cards and return two cards to Court Deck	                (Normally blocks stealing but it would break my code to do)
Captain	        Steal	        Take two coins from another player	                                Block stealing
Contessa			                                                                                Block assassination


1 Human player
- What card effect player uses
- If requires target, select CPU. Cancel if only 1 living cpu. 
2 "CPUs"
- Each needs 2 cards to start, randomly taken from the deck
- 15 Cards total, 3 per character, can't exceed 3 at a time. 
- Have a global variable tracking if there are 2 living cpus, 1 living cpus, or 0 living cpus. 0 = win, 1 and 2 just allow for cpus to have separate decision making patterns

Each object needs a coins value
- 10+ coins forces a coup, needs to choose which player



Each decision must be associated with some value(like an int). When a player/cpu wants to block an action, the action had to have happened and then properly reversed by checking what the value was. However, the target of a block must also have the decision of calling a bluff on the ability to block an action, in which case the action goes through if the call was right and doesn't if the call was wrong. Block and Call must therefore be separate methods that are chosen on different levels of the decision tree. 

Issues that still need to be workshopped:
1. Block
2. CallBluff
3. Decision Tree(inMain)
    a. Dialogue/flavor text
4. Iterating the tree
5. Display
    a. Card portraits
        i. CPU card amount, but only the back. 
    b. Explanation of the game
    c. coins of the player and CPU
6. Actually I don't even know if the variables I'm using are going to carry over to main but we ball