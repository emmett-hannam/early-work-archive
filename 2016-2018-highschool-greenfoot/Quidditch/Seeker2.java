import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Seeker2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Seeker2 extends Actor
{
    /**
     * Act - do whatever the Seeker2 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act() 
    {
        move(-5);
        if(Greenfoot.isKeyDown("Right"))
        {
          setImage("Right1.png");
          move(-5);
            
        }
        if(Greenfoot.isKeyDown("Left"))
        {
          setImage("Left1.png");
          move(15);
            
        }
        if(isTouching(Snitch.class))
        {
            removeTouching(Snitch.class);
            Greenfoot.playSound("applause.wav");
            
        }
    }    
}
