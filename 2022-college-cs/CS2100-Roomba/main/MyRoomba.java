package main;

import world.Move;
import world.Roomba;

public class MyRoomba extends Roomba{
	
	private boolean w = false;
	private int twirl = 0;
	
	/*You can put variables here if it will be helpful*/
	/*Examples: Roomba is currently turning, Roomba is trying to get to some new direction, etc. */

	public MyRoomba(int x, int y, int radius) {
		super(x, y, radius);
	}

	
	@Override
	public Move makeMove() {
		
		double r = Math.random();
		
		if ( this.frontBumper ) {
			if (r > 0.5) {
				return Move.TURNCOUNTERCLOCKWISE;
			} 
			return Move.TURNCLOCKWISE;
		}
		
		if ( !this.wallSensor && w) {
			w = false;
			if ( r > 0.85) {
				return Move.TURNCOUNTERCLOCKWISE;
			}
			else if ( r > 0.7 ) {
				return Move.TURNCLOCKWISE;
			}
			return Move.FORWARD;
		}
	
		if ( this.wallSensor ) {
			w = true;
			if ( r > 0.98) {
				return Move.TURNCOUNTERCLOCKWISE;
			}
			return Move.FORWARD;
		}
		
		if ( this.infraredSensor < 5 ) {
			if ( r > 0.98) {
				return Move.TURNCLOCKWISE;
			}
			else if ( r > 0.96 ) {
				return Move.TURNCOUNTERCLOCKWISE;
			}
		}
		
		if ( this.infraredSensor < 20 ) {
			if ( r > .97 ) 
				return Move.TURNCOUNTERCLOCKWISE;
			if ( r > .95 ) 
				return Move.TURNCLOCKWISE;
		}
		

		
		
		
		//otherwise just move forward
		return Move.FORWARD;
	}
	
	/*
	@Override
	public Move makeMove() {
		
		
		double r = Math.random();
		
		if ( this.frontBumper ) {
			if (r > 0.2) {
				return Move.TURNCOUNTERCLOCKWISE;
			} 
			return Move.TURNCLOCKWISE;
		}
		
		if ( this.infraredSensor > 30 && this.infraredSensor < 50) {
			if ( r > 0.9 ) {
				return Move.TURNCLOCKWISE;
			}
			if ( r > 0.85 ) {
				return Move.TURNCOUNTERCLOCKWISE;
			}
		}
		
		if ( this.wallSensor ) {
			if ( r > 0.9 ) {
				return Move.TURNCLOCKWISE;
			}
			if ( r > 0.85 ) {
				return Move.TURNCOUNTERCLOCKWISE;
			}
		}

		
		
		
		//otherwise just move forward
		return Move.FORWARD;
	}
	*/
}
