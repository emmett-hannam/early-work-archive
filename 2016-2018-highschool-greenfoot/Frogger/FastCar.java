import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class FastCar extends SmoothMover
{
    private boolean goingLeft;
    private double speed;
    

    public FastCar( boolean goingLeft )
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
        // Make the fastcar move forward
        move((int)(Math.random()*10)+1); 
        // Once its x coordinate is close enough to whichever
        // edge the fastcar is moving toward, make it teleport
        // back to the other side. When it teleports, makes it speed 
        // change to a random number (you choose your own range).
          if ( isAtEdge())
        {
            getWorld().removeObject(this);
        }
    }    
  
}
