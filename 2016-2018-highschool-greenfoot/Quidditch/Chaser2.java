import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Chaser2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Chaser2 extends Actor
{
    /**
     * Act - do whatever the Chaser2 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act() 
    {
                if(Greenfoot.isKeyDown("E"))
        {
            setLocation( getX(), getY() +5);
        }
        if(Greenfoot.isKeyDown("D"))
        {
            setLocation( getX(), getY() -5);
        }        
        if (Math.random()<0.02)
        {
            turn((int)(Math.random()*31)-15);
        }
        if (Greenfoot.isKeyDown("C"))
        {
            if (Math.random()<0.01)
            {
                 Quaffle Q1 = new Quaffle();
                 Q1.setRotation(getRotation());
                 getWorld().addObject(Q1, getX(), getY() );
            }
        }
        if (isTouching(Bludger.class))

        {
            removeTouching(Bludger.class);
            setLocation((int)(Math.random()*1000),(int)(Math.random()*530));
        }
    }    
}
