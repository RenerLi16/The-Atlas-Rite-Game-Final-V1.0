import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class FadeOverlay here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Screen extends Actor
{
    /**
     * Act - do whatever the FadeOverlay wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    String animation;
    public Screen(){
        GreenfootImage emptyImage = new GreenfootImage(1300, 700);
    	emptyImage.setColor(new Color(5, 5, 5));
    	emptyImage.fillRect(0, 0, 1300, 700);
    	setImage(emptyImage);
    	setLocation(-650, 350);
    	String animation = null;
    }
    public void fadeIn(){
    	setLocation(-650, 350);
    	animation = "in";
    }
    public void fadeOut(){
    	setLocation(650, 350);
    	animation = "out";
    }
    public void act(){
    	if (animation != null) {
    	    if (animation.equals("in")){
    	        setLocation((800-getX())/30+getX(),getY());
    	        if (getX()>=650){
    	            setLocation(650, getY());
    	            animation = null;
    	        }
    	    } else {
    	        setLocation((1950-getX())/30+getX(),getY());
    	        if (getX()>=2100){
    	            setLocation(-650, getY());
    	            animation = null;
        	}
            }
    	}
    }

}
