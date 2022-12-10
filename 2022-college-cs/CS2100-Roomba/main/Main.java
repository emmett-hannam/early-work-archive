package main;

import java.awt.Dimension;

import javax.swing.JFrame;

import world.Room;
import world.RoombaGUI;
import world.RoombaSimulator;

public class Main {
	
	public static void main(String[] args) {
		
		for ( int i = 0; i < 5; i++ ) {
			Room r = new Room(500, 400, 20);
			MyRoomba robo = new MyRoomba(250, 200, 10);
			
			RoombaSimulator sim = new RoombaSimulator(robo, r);
			
			RoombaGUI gui = new RoombaGUI(sim);
			gui.setSize(new Dimension(800,400));
			gui.setVisible(true);
			gui.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			
			sim.setGui(gui);
			sim.simulate();
		}
		
		
	}
}