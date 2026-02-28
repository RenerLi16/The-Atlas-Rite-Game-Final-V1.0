import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class SoundMaker here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SoundMaker extends Actor
{
    /**
     * Act - do whatever the SoundMaker wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    static GreenfootSound ambience;
    static GreenfootSound falling;
    static GreenfootSound moving;
    static GreenfootSound climbing;
    static GreenfootSound portal;
    static GreenfootSound button;
    static GreenfootSound fire;
    static GreenfootSound intro;
    static int target=100;
    static int current=100;
    public static void volume(int volume){
        intro.setVolume(volume);
        ambience.setVolume(volume);
    }
    public SoundMaker(){
        ambience = new GreenfootSound("SWORD.mp3");
        falling = new GreenfootSound("THUD.mp3");
        moving = new GreenfootSound("THUD.mp3");
        climbing = new GreenfootSound("THUD.mp3");
        portal = new GreenfootSound("THUD.mp3");
        button = new GreenfootSound("THUD.mp3");
        fire = new GreenfootSound("FIRE.mp3");
        intro = new GreenfootSound("LEGEND.mp3");
    }
    public static void stopFalling(){
        falling.stop();
    }
    public static void playSound(String name){
        switch (name){
            case "ambience": 
                ambience.playLoop();
                break;
            case "falling": 
                falling.play();
                break;
            case "moving": 
                moving.play();
                break;
            case "climbing": 
                climbing.play();
                break;
            case "portal": 
                portal.play();
                break;
            case "button":
                button.play();
                break;
            case "intro":
                intro.playLoop();
                break;
            
        }
    }
    public static void stopAll(){
        ambience.stop();
        falling.stop();
        moving.stop();
        climbing.stop();
        portal.stop();
        button.stop();
        intro.stop();
    }
}
