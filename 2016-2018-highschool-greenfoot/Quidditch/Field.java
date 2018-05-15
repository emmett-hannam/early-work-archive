import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Field here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Field extends World
{

    /**
     * Constructor for objects of class Field.
     * 
     */
    public Field()
    {    
        super(1000, 530, 1); 
        GoalHoop G1 = new GoalHoop();
        addObject(G1, 59, 116);
        Seeker S1 = new Seeker();
        addObject(S1, getWidth()/2+30, getHeight()/2);
        Seeker2 S2 = new Seeker2();
        addObject(S2, getWidth()/2-30, getHeight()/2);
        Beater B1 = new Beater ();
        addObject(B1, 250, getHeight()/2); 
        Beater2 B2 = new Beater2 ();
        addObject(B2, 900, getHeight()/2);
        Chaser C1 = new Chaser ();
        addObject(C1, 100, getHeight()/2);
        Chaser2 C2 = new Chaser2 ();
        addObject(C2, 750, getHeight()/2);
        if ((Math.random()<0.01))
        {
            Snitch S123 = new Snitch();
            addObject(S123,(int)(Math.random()*1000),(int)(Math.random()*530));
        }
        
     }
 }

