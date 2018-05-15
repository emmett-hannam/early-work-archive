import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Ambulance extends SmoothMover
{
    private boolean goingLeft;
    private double speed;
    private boolean goingRight;

    public Ambulance( boolean goingLeft )
    {
        this.goingLeft = goingLeft;
        if ( goingLeft )
        {
            setRotation( 180 );
        }

        // Set the speed to a random value, choose your own range
    }

   
    public void act() 
    {
        // Make the ambulance move forward
        move((int)(Math.random()*10));
        // Once its x coordinate is close enough to whichever
      
        if ( isAtEdge())
        {
            getWorld().removeObject(this);
        }

        // edge the ambulance is moving toward, make it teleport
        // back to the other side. When it teleports, makes it speed 
        // change to a random number (you choose your own range).
        
    }    

}
