import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class StartButton here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class InfoButton extends Actor {
    GreenfootImage pattern=new GreenfootImage("InfoButton.png");
    boolean flag;
    public InfoButton() {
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


