import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Button1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ButtonA extends Actor
{
    private GreenfootImage off = new GreenfootImage("ButtonA.png");
    private GreenfootImage on = new GreenfootImage("ButtonA_Pressed.png");
    boolean pressed;
    pair pos=new pair(0,0);
    /**
     * Act - do whatever the Button1 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public ButtonA() {
    }
    public ButtonA(int a,int b, pair _pos) {
        off.scale(a,b);
        on.scale(a,b);
        pos=_pos;
        getImage().scale(a,b);
    }
    public void setPressed(boolean x) {
        pressed=x;
    }
    public void act()
    {
        if(pressed) {
            press();
        } else {
            leave();
        }
        // Add your action code here.
    }
    public void press() {
        setImage(on);
    }
    public void leave() {
        setImage(off);
    }
    public boolean getstat() {
        return pressed;
    }
    public pair getPos() {
        return pos;
    }
}
