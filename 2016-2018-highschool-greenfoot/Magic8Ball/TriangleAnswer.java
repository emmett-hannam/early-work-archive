import greenfoot.*;


public class TriangleAnswer extends Actor
{
    public void randomize()
    {
        /*
         * In this randomize method you will practice a bit of 
         * variables, random numbers, and if/else if/else statements.
         * 
         * You can chain together an infinite number of else if's after
         * your first else.  You do not have to have a final else, but
         * it is often a good idea.
         * 
         * The below steps are <not> the best way to do this task,
         * but utilize your current knowledge.
         */ 
        //Create a variable and store a random int from {1,2,3...20}
        
          int randomInt = (int)(Math.random()*21);
          
          
          
          if ( randomInt == 1)
          {
              setImage("1.png");
          }
          else if ( randomInt == 2)
          {
              setImage("2.png");
          }
          else if ( randomInt == 3)
          {
              setImage("3.png");
          }
          else if ( randomInt == 4)
          {
              setImage("4.png");
          }
           else if ( randomInt == 5)
          {
              setImage("5.png");
          }
          else if ( randomInt == 6)
          {
              setImage("6.png");
          }
          else if ( randomInt == 7)
          {
              setImage("7.png");
          }
          else if ( randomInt == 8)
          {
              setImage("8.png");
          }
          else if ( randomInt == 9)
          {
              setImage("9.png");
          }
          else if ( randomInt == 10)
          {
              setImage("10.png");
          }
          else if ( randomInt == 11)
          {
              setImage("11.png");
          }
          else if ( randomInt == 12)
          {
              setImage("12.png");
          }
          else if ( randomInt == 13)
          {
              setImage("13.png");
          }
          else if ( randomInt == 14)
          {
              setImage("14.png");
          }
          else if ( randomInt == 15)
          {
              setImage("15.png");
          }
          else if ( randomInt == 16)
          {
              setImage("16.png");
          }
          else if ( randomInt == 17)
          {
              setImage("17.png");
          }
          else if ( randomInt == 18)
          {
              setImage("18.png");
          }
          else if ( randomInt == 19)
          {
              setImage("19.png");
          }
          else
          {
              setImage("20.png");
          }
         /* (this is not a field, just a local variable to this method)
         * Ask if your variable is 1, if so set its image to 1.png
         * Otherwise, ask if it is 2, if so set its image to 2.png
         * Otherwise, ask if it is 3, if so set its image to 3.png
         * ...repeat up until the 20th, which should be 20.png
         * The last one should be an else, not an else if.
         * Copy and paste will be helpful after you do a few of these.
         */
    }
    
    
}
