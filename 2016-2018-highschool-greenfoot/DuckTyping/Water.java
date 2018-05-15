import greenfoot.*;

public class Water extends World
{
    // Create one field called duckPercent
    private double duckPercent = 0.005;
    // It will be a variable to represent the small chance of a duck
    // being built - set it to 0.005
    
    public Water()
    {    
        super(1000, 800, 1); 
        Gator g1 = new Gator();
        addObject(g1, 80, 690);
         Gator g2 = new Gator();
        addObject(g2, 220, 690);
       Gator g3 = new Gator();
        addObject(g3, 360, 690);
       Gator g4 = new Gator();
        addObject(g4, 500, 690);
       Gator g5 = new Gator();
        addObject(g5, 640, 690);
       Gator g6 = new Gator();
        addObject(g6, 780, 690);
         Gator g7 = new Gator();
        addObject(g7, 920, 690);
      
      
        }
      
    public void act()
    {
       //Check if a random number is less than the duckPercent
        if (Math.random()< duckPercent)
        {
            Duck d1 = new Duck();
            addObject(d1, (int)(Math.random()*901)+50, 60);
            duckPercent += 0.0005;
           
            
           
            
            
        }
        //  -> If so, build a new duck
        //  -> Place the duck at a random x coordinate from 50-950
        //  -> and a y coordinate of 50.  ( [50-950], 50).
        //  -> Also, increase the duckPercent by a small amount (0.0005)
        
     
    }
}
