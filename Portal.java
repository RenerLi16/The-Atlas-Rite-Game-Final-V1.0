import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Gate1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Portal extends Actor
{
    private GreenfootImage on = new GreenfootImage("GateP.png");
    private GreenfootImage off = new GreenfootImage("GateP_Closed.png");
    public boolean flag=true;
    /**
     * Act - do whatever the Gate1 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public Portal() {
    }
    public Portal(int a,int b) {
        getImage().scale(a,b);
        off.scale(a,b);
        on.scale(a,b);
    }
    public void setFlag(boolean x) {
        flag=x;
    }
    public void act()
    {
        if(flag) {
            open();
        } else {
            close();
        }
        // Add your action code here.
    }
    public void open() {
        setImage(on);
    }
    public void close() {
        setImage(off);
    }
    public boolean getFlag() {
        return flag;
    }
}
