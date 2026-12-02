# s1-final-project

I want to make Coup, the card game as my final project. 

I need to set up the card effects

Character       Action          Effect                                                              Passives
                Income	        Take 1 coin	
                Foreign Aid	    Take 2 coins	
                Coup	        Pay 7 coins to force a player to lose a character card	
Duke	        Tax	            Take 3 coins	                                                    Block foreign aid
Assassin	    Assassinate	    Pay 3 coins to force a player to lose a character card	
Ambassador	    Exchange	    Take two cards and return two cards to Court Deck	                Block stealing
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



