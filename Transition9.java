import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class EndScreen here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Transition9 extends World
{
    private int alpha = 0;
    private GreenfootImage background;
    /**
     * Constructor for objects of class EndScreen.
     * 
     */
    public Transition9()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1300, 700, 1); 
        background = new GreenfootImage("9.png"); 
        background.scale(1300,700);
        background.setTransparency(alpha);
        setBackground(background);
    }
    public void act() {
        fadeIn();
    }
    private void fadeIn() {
        //showStartButton();
        if (alpha < 254) {
            alpha += 2;
            background.setTransparency(alpha);
            setBackground(background);
        } else {
            Greenfoot.setWorld(new Transition10());
        }
    }
}
