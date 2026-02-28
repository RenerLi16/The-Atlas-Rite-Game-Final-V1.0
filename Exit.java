import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Exit here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Exit extends Actor
{
    boolean flag=false;
    GreenfootImage original=new GreenfootImage("Exit.png");
    GreenfootImage lit=new GreenfootImage("Exit_Lit.png");
    /** 
     * Act - do whatever the Exit wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public Exit() {
        
    }
    public Exit(int a,int b) {
        original.scale(a,b);
        lit.scale(a,b);
        setImage(original);
    }
    public void act()
    {
        if(flag) {
            setImage(lit);
        }
        // Add your action code here.
    }
    public void lightUp() {
        flag=true;
    }
}
