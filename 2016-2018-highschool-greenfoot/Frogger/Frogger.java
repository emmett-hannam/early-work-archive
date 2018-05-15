import greenfoot.*;

public class Frogger extends Actor
{
    // Make any fields you think a frogger needs
    // It definitely needs to know how many lives it has left
    // and what score it has.
    private int l = 0;
    int lives = 3;
    // Use the showText method from the world to constantly
    // show how many lives the Frogger has left and
    // also show how many times the Frogger has made it to the other
    // side of the screen.

    // The frog should move up/down/left/right
    // The frog should lose a life when hitting a vehicle
    // The frog should teleport back to the bottom after hitting a vehicle
    // When the frog runs out of lives have the entire program stop
    // Look for a Greenfoot method to do this.

    // Once you get the basics down, add your own touches to make
    // the program even better.

    public void act()
    {
        World w = getWorld();
        if ( l <= 30 )
        {
            if (Greenfoot.isKeyDown("up"))
            {
                setLocation( getX(), getY()-1 -l);
            }
            if(Greenfoot.isKeyDown("down"))
            {
                setLocation( getX(), getY()+1 +l);
            }
            if(Greenfoot.isKeyDown("left"))
            {
                setLocation( getX()-1 - l, getY());
            }
            if(Greenfoot.isKeyDown("right"))
            {
                setLocation( getX()+1 + l,getY());

            }
            if(getY()<= 0 ) 
            {
                l ++;
                setLocation( getX(), 700);
                w.showText("" + l, 550, 30);
            }
        }
        if(isTouching(Ambulance.class))
        {
         setLocation( w.getWidth()/2 , 650);
         lives --;
         }
         if(isTouching(Car.class))
        {
         setLocation( w.getWidth()/2 , 650);
         lives --;
         }
         if(isTouching(FastCar.class))
        {
         setLocation( w.getWidth()/2 , 650);
         lives --;
         }
         w.showText(""+ lives, 30, 30);
         if (lives <= 0)
         {
             Greenfoot.stop();
         }
    }
}