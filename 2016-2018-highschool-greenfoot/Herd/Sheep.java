import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)


public class Sheep extends Actor
{
   //sheep are dumb, they know nothing permanently


   //constructors

   // just want a sheep to exist
   public Sheep()
   {
       turn( (int)(Math.random() * 360 ) );
   }


   //methods

   public void act()
   {
        int x = (int)(Math.random() * 11 ) - 5;
        int y = (int)(Math.random() * 11 ) - 5;
        setLocation( getX() + x, getY() + y );	
   }
}