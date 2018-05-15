import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Highway extends World
{
     
    public Highway()
    {    
        
        super(600, 700, 1); 
        Frogger f = new Frogger();
        addObject(f, getWidth()/2, 650);
        // Build the frog, place it on the bottom

        // Build some cars and ambulances, 
        // they take a true or a false as a parameter when built
        // ie:  new Ambulance( true )
        // Look at the classes there to see why they need that.

    }
    public void act ()
    {
       
        if (Math.random()<0.003)
        {
            Ambulance a = new Ambulance(false);
            addObject(a, 0, 560);
           addObject(a, 0, 270);
        }
        if (Math.random()<0.006)
        {
          FastCar f = new FastCar(true);
          addObject(f,600, 505);
        }
         if (Math.random()<0.01)
        {
          Car c = new Car( false ) ;
          addObject ( c, 0, 435);
        }
         if (Math.random()<0.01)
        {
            Car c = new Car(true);
            addObject(c, 600 , 380);

        }
       
        if (Math.random()<0.005)
        {
          FastCar f = new FastCar(true);
          addObject(f, 600, 215);
        }
         if (Math.random()<0.01)
        {
          Car c = new Car(false);
          addObject(c,0,145);
        }
         if (Math.random()<0.001)
        {
          Ambulance a = new Ambulance(true);
          addObject (a, 0,90);
        }
        
        
    }
}
