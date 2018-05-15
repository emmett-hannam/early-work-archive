import greenfoot.*;

public class Duck extends SmoothMover
{
    // (A) Create four total fields
    private static int duckScore = 0;
    private static int duckLives = 10;
    private  double duckVel = 0.0;
    private String aKey = (char)(Math.random()*26 + 'A') + "";
    //  1 - A score variable starting at 0, all ducks share this
    //  2 - A lives left variable starting at 10, all ducks share this
    //  3 - A velocity variable starting at 0.0
    //  4 - A variable to represent which keyboard key the duck uses
    //      Set this variable to a random String from "A" to "Z"

    //(B) Uncomment these two lines once you have built the above fields
    //    Change the myKey variable use here to whatever you named yours
    public Duck()
    {
        getImage().setFont(new Font("VERDANA",true,false, 20));
        getImage().drawString(aKey, 50, 80 );
    }

    public void act() 
    {
        // Display the number of lives left at (250, 50)
        World e = getWorld();
        e.showText("" + duckLives, 250, 50);
        e.showText("" + duckScore, 750,50);
        setLocation(getX(), getY()-duckVel);
        duckVel -= 0.1;
        // Display the current score at (750, 50)

        // Teleport slightly down the screen - use your velocity variable     

        // Increase your velocity a tiny amount (0.1)

        // Check if you are hitting a Gator
        if (isTouching(Gator.class))
        {
            duckLives --;
            Greenfoot.playSound("quack.mp3");
            getWorld().removeObject(this);
        }
        else if (Greenfoot.isKeyDown(""+aKey))
        {
            duckScore ++; 
            getWorld().removeObject(this);
        }

        if (duckLives <= 0)
        {
            Greenfoot.stop();
            e.showText("Game Over", e.getWidth()/2,e.getHeight()/2);

        }

        //  -> If so, remove one from the lives variable
        //  -> Play the quack.mp3 sound
        //  -> Remove yourself
        // Otherwise ask if the correct key is being pressed
        //  -> If so, increase the score
        //  -> Remove yourself

    }    
}
