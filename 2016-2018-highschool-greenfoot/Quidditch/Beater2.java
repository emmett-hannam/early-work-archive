import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Beater2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Beater2 extends Actor
{
    /**
     * Act - do whatever the Beater2 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act() 
    {
        if(Greenfoot.isKeyDown("S"))
        {
            setLocation( getX(), getY() +5);
        }
        if(Greenfoot.isKeyDown("W"))
        {
            setLocation( getX(), getY() -5);
        }        
        if (Math.random()<0.02)
        {
            turn((int)(Math.random()*61)-30);
        }
        if (Greenfoot.isKeyDown("X"))
        {
            if (Math.random()<0.01)
            {
                 Bludger B2 = new Bludger();
                 B2.setRotation(getRotation());
                 getWorld().addObject(B2, getX(), getY() );
            }
        }
        if (isTouching(Quaffle.class))
        {
            removeTouching(Quaffle.class);
        }
    }    
}
