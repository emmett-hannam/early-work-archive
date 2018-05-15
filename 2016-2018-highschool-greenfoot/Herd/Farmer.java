import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
public class Farmer extends Actor
{
    //fields
    private Sheep[] flock;

    //constructors
    public Farmer()
    {

    }   

    //methods
    public void act() 
    {
        if ( Greenfoot.isKeyDown( "up" ) )
        {
            pushSheepAway();
        }
        if ( Greenfoot.isKeyDown( "down" ) )
        {
            pullSheepIn();
        }
    }

    public void pushSheepAway()
    {
        for ( int i = 0; i < flock.length; i++ )
        {
            flock[i].move( 10 );
        }
    }
    
    public void pullSheepIn()
    {
        for ( int i = 0; i < flock.length; i++ )
        {
            flock[i].move( -10 );
        }
    }
    
    
    
    
    public void buildFlock(int numSheep)
    {
        flock = new Sheep[numSheep];
        for ( int i = 0; i < flock.length; i++ )
        {
            flock[i] = new Sheep();
            getWorld().addObject( flock[i], getX(), getY() );
        }
    }


}
