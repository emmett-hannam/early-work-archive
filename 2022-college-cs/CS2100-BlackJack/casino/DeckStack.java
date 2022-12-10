package casino;

/**
 * A stack of more than one deck used in a casino game
 *
 */
public class DeckStack {
	
	private Deck[] decks;
	private int p;
	private int k;
	
	public DeckStack(int numDecks) {
		decks = new Deck[numDecks];
		for ( int i = 0 ; i < numDecks; i++ ) {
			decks[i] = new Deck();
		}
		p = 0;
		k = 0;
	}
	
	public Card dealTopCard() {
		p++;
		if ( p > 51) {
			p = 0;
			k++;
		}
		return decks[k].dealTopCard();
	}
	
	protected void restoreDecks() {
		p = 0;
		k = 0;
		for ( int i = 0; i < decks.length; i++ ) {
			decks[i].shuffle();
		}
	}
	
	public int cardsLeft() {
		int j = 0;
		for ( int i = 0; i < decks.length; i++ ) {
			j += decks[i].cardsLeft();
		}
		return j;
	}
	
	
	
}
