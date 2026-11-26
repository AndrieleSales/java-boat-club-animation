import java.util.List;

/**
 * A class representing shared characteristics of objects.
 *
 * @author (Andriele Sales)
 * @version (06/05/2026)
 */
public abstract class Drawable
{
    private int xPosition;
    private int yPosition;
    private String color;
    private boolean isVisible;

    /**
     * Create a new object at default position with default color.
     * @param anXPosition the object's x position
     * @param aYPosition the object's y position
     * 
     */
    public Drawable(int anXPosition, int aYPosition)
    {
        xPosition = anXPosition;
        yPosition = aYPosition;
        color = "black";
        isVisible = false;
    }

    /**
     * Return the object's x position
     * @return xPosition
     */
    public int getXPosition()
    {
        return xPosition;
    }

    /**
     * Return the object's y position
     * @return yPosition
     */
    public int getYPosition()
    {
        return yPosition;
    }
    
        /**
     * Return whether this object is set to be visible or not
     * @return isVisible
     */
    public boolean isVisible()
    {
        return isVisible;
    }

    /**
     * Return this object's colour string.
     * @return color
     */
    public String getColor()
    {
        return color;
    }

    /**
     * Make this object visible. If it was already visible, do nothing.
     */
    public void makeVisible()
    {
        isVisible = true;
        draw();
    }

    /**
     * Make this object invisible. If it was already invisible, do nothing.
     */
    public void makeInvisible()
    {
        erase();
        isVisible = false;
    }
    
    /**
     * Erase the object
     */
    private void erase()
    {
        if (isVisible) {
            Canvas canvas = Canvas.getCanvas();
            canvas.erase(this);
        }
    }
    
    /**
     * Draws an image of the object on the canvas
     * 
     * Q1a (ii)
     */
    abstract protected void draw();
    
    /**
     * Return the object's ID.
     * @return The ID of this object.
     * 
     */
    abstract protected int getBoatId();
}