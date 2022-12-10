package agents;

import casino.BlackjackPlayer;
import casino.Card;
import casino.Move;

public class MyBlackjackPlayer extends BlackjackPlayer{

	private int ctr;
	private int c;
	
	public MyBlackjackPlayer() {
		ctr = 0;
		c = 0;
	}
	
	@Override
	public int getBet() {
		
		if ( this.getChips() <= 0 || this.getChips() >= 5000) {
			return 0;
		}
		
		if ( c >= 22 ) {
			return this.getChips()*3/4;
		}
		
		return 1;
	}

	@Override
	public Move getMove() {
		int temp = swisher(this.dealer.getVisibleCard().getRank());
		
		for ( int i = 0; i < this.cards.size(); i++ ) {
			temp += swisher(this.cards.get(i).getRank());
		}
		
		temp += c;
		
		if ( this.handScore() <= 10 ) {
			return Move.HIT;
		}
		
		if (this.dealer.getVisibleCard().getRank() >= 10  && this.handScore() <= 14 && temp <= -5) {
			return Move.HIT;
		}
		
		
		return Move.STAY;
	}

	@Override
	public void handOver(Card[] dealerHand) {
		/**
		 * If you care about looking at the dealer's hand once
		 * the hand is over, then you can do it here. This method
		 * is called automatically after every hand and a copy of the dealer's
		 * final hand is given to you to process.
		 */
		for ( int i = 0; i < dealerHand.length; i++ ) {
			ctr++;
			c += swisher(dealerHand[i].getRank());
		}
		
		for ( int i = 0; i < this.cards.size(); i++ ) {
			ctr++;
			c += swisher(this.cards.get(i).getRank());
		}
		
		if (ctr > 242) {
			ctr = 0;
			c = 0;
		}
		
	}
	
	public int swisher(int i) {
		if ( i >= 2 && i <= 6 ) {
			return 1;
		}
		if ( i >= 10 ) {
			return -1;
		}
		return 0;
	}

	
}
