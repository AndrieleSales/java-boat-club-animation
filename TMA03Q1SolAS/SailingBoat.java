import java.awt.Polygon;

/**
 * A sailing boat that can be manipulated and drawn on a canvas.
 *
  * @author (Andriele Sales)
 * @version (04/05/2026)
 */
public class SailingBoat extends Boat
{
    // A field that displays the mast height. Q1c(i)
    private int mastHeight;
    // A field that displays the mast width. Q1c(i)
    private int mastWidth;

    /**
     * Create a new sailing boat at default position with default mast dimensions.
     * 
     * Q1C(i)
     */
    public SailingBoat (int xPosition, int yPosition, int height, int width)
    {
        super(xPosition, yPosition);
        mastHeight =  height;
        mastWidth =  width; 
    
    }

    /**
     * Return a string describing this object, including information
     * from its superclass, Boat.
     *
     *Q1c (ii)
     */
    @Override
    public String toString()
    {
        return super.toString() + " is a sailing boat with boatId " + getBoatId();
    }
    
    
    /**
     * Draws an image of the sailing boat on the canvas
     * 
     * Q1c (iii)
     */
    @Override
    public void draw()
    {
        super.draw();
        Canvas canvas = Canvas.getCanvas();
        Boat boat = new Boat (getXPosition(), getYPosition());
        int x = getXPosition();
        int y = getYPosition();
        int[] xpoints = {x + 100, x + 100 + mastWidth, 
                x + 100 + mastWidth, x + 100
            };
        int[] ypoints = {y, y, y - mastHeight, y - mastHeight 
            };
        canvas.draw(boat, getColor(), new Polygon(xpoints, ypoints, 4));
        }
    }    
