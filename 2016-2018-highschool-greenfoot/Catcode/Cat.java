import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Cat here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Cat extends Actor
{
    /**
     * Act - do whatever the Cat wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act() 	
    
    {
        move(5/2);

        if ( Greenfoot.isKeyDown("Left") )
        {
            turn( 5 );
            setImage("leftCat.png");
        }

        else if( Greenfoot.isKeyDown("Left") )
        {
            setImage("wombat.png");
        }

        if (Greenfoot.isKeyDown("Space") )
        {

            Furball yucky = new Furball();
            getWorld().addObject(yucky, getX(), getY() );
            setRotation((int)(Math.random()*361));
        }

        if (isTouching( Mouse.class ))
        {
            removeTouching( Mouse.class );
        }
        if (isAtEdge())
        {
            removeTouching( Cat.class );    
        }

    }    
}
