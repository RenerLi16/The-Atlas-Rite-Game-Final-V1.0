import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Tutorial here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Tutorial extends World
{
    InfoButton info;
    /**
     * Constructor for objects of class Tutorial.
     * 
     */
    public Tutorial()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1300, 700, 1);
        setBackground("Tutorial.png");
        info=new InfoButton();
        addObject(info,1200,80);
        
    }
    public void act() {
        if(info.pressed()) {
            SoundMaker.volume(0);
            Greenfoot.setWorld(new StartScreen());
        }
    }
}
