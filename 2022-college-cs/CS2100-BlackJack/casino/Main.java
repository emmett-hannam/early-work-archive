package casino;

import java.util.ArrayList;

import agents.MyBlackjackPlayer;

public class Main {
	
	public static void main(String[] args) {
	 	ArrayList<Integer> a = new ArrayList<>();
		
		for ( int j = 0; j < 10; j++ ) {
			System.out.println("Let's play some blackjack!");
			
			int numGames = 10000;
			MyBlackjackPlayer p = new MyBlackjackPlayer();
			BlackjackDealer dealer = new BlackjackDealer(p);
			p.setDealer(dealer);
			
			for(int i = 0; i < numGames; i++) {
				dealer.playHand();
			}
			
			System.out.println("_____________SUMMARY_______________");
			System.out.println("FINAL CHIP COUNT: " + p.getChips());
			a.add(p.getChips());
		}
		double h = 0;
		for (Integer i : a) {
			h += i;
			System.out.println(i);
		}
		h /= 10.0;
		System.out.println("\nAverage: " + h);
		System.out.println("\nStandard Deviation: " + stddev(a, h));
		
	}
	
	public static double stddev(ArrayList<Integer> a, double m) {
		double d  = 0.0;
		for (int i = 0; i < a.size(); i++ ) {
			d += Math.pow((a.get(i) - m), 2);
		}
		return Math.sqrt(d)/9;
	}

}
