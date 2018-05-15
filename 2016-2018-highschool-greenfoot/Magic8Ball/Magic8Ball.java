import greenfoot.*;

public class Magic8Ball extends Actor
{
    //Leave this field alone, this will be the Triangle on the screen
    private TriangleAnswer triangle = new TriangleAnswer(); 

    public void act() 
    {
        // Ask if the mouse has been dragged on this magic 8 ball
        // If so, build a MouseInfo variable and get the mouse from Greenfoot
        // Teleport the magic 8 ball to the location of the Mouse
        // Ask if you are touching a TriangleAnswer
        // If so, remove the TriangleAnswer
        MouseInfo m = Greenfoot.getMouseInfo();
        
        if(Greenfoot.mouseDragged(this))
        {
            Greenfoot.getMouseInfo();
            setLocation(m.getX(), m.getY());

            if(isTouching(TriangleAnswer.class))
            {
                removeTouching(TriangleAnswer.class);
            }
        }

        // Ask if the mouse has stopped being dragged on the current object
        if(Greenfoot.mouseDragEnded(this))
        {
         triangle.randomize();
         int xMove = (int)(Math.random()*201)-100;
         int yMove = (int)(Math.random()*201)-100;
         getWorld().addObject(triangle, getX() + xMove, getY() + yMove);
        }
        // If so, call the triangle's randomize method
        // Do you remember how to call someone else's method? 
        // You need a variable for them...which we have.
         
        // Create two variables, xMove and yMove, set them to 
        //        a random value from {-100, -99, -98, ... 99, 100 }
        // add the triangle to the world at (yourX + xMove, yourY + yMove)
    }    
}
