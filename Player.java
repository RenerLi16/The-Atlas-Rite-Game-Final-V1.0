import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Player here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Player extends Actor
{
    /**
     * Act - do whatever the Player wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    GreenfootImage originalImage = new GreenfootImage(getImage()); // snapshot the original
    GreenfootImage mirroredImage = new GreenfootImage(originalImage);
    int xpos;
    int ypos;
    int xv;
    int yv;
    int movement;
    boolean direction;
    public Player(int xposs,int yposs) {
        originalImage = new GreenfootImage(getImage());   // snapshot original
        mirroredImage = new GreenfootImage(originalImage); // duplicate
        mirroredImage.mirrorHorizontally();               // flip the duplicate
        xpos=yposs;
        ypos=xposs;
        originalImage.scale(60,60);
        mirroredImage.scale(60,60);
        setImage(originalImage);
        direction=true;
        movement=0;
    }
    int targetX; int targetY; boolean doStuff; int yVelocity; int timer=0;
    public void act(){
        timer++;
        if (doStuff){
            if (getX()!=targetX){
                if (targetX>getX()){
                    setLocation(getX()+4,getY());
                    setImage(originalImage);
                }
                else {
                    setLocation(getX()-4,getY());
                    setImage(mirroredImage);
                }
            }
            else if (getY()!=targetY){
                if (targetY>getY()){
                    setLocation(getX(), getY()+yVelocity);
                    yVelocity++;
                }
                else {
                    setLocation(getX(),getY()-5);
                        if (timer%30==0)
                            SoundMaker.stopFalling();
                        SoundMaker.playSound("falling");
                        SoundMaker.playSound("climbing");
                }
            }
            if (getX()==targetX && getY() == targetY){
                doStuff=false;
            }
        }
    }
    public void moveTo(pair x){
        xpos=x.second;
        ypos=x.first;
        if (!doStuff){
            targetX= xpos*100;
            targetY=(ypos*100-10);
            timer = 0;
            doStuff=true;
            yVelocity=0;
        }
    }
    public void setPos(pair x) {
        xpos=x.second;
        ypos=x.first;
        targetX= xpos*100;
        targetY=(ypos*100-10);
        setLocation(targetX,targetY);
    }
    public boolean isMoving(){
        return doStuff;
    }
    public pair getPos() {
        pair tmp=new pair(ypos,xpos);
        return tmp;
    }
    public int getMovement() {
        return movement;
    }
}






