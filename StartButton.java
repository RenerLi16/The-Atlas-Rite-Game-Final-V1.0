import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class StartButton here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class StartButton extends Actor {
    GreenfootImage pattern=new GreenfootImage("startButton.png");
    boolean flag;
    public StartButton() {
        flag=false;
        pattern.scale(100,100);
        setImage(pattern);
    }

    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            flag=true;
        }
    }
    
    public boolean pressed() {
        return flag;
    }
}


