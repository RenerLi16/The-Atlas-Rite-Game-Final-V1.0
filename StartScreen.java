import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class StartScreeen here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class StartScreen extends World {
    private int alpha = 0;
    private GreenfootImage background;
    private boolean showButton = false;
    Screen screen = new Screen();
    StartButton button = new StartButton();
    InfoButton info = new InfoButton();

    public StartScreen() {    
        super(1300, 700, 1, false);
        background = new GreenfootImage("startBackground.png"); 
        background.scale(1300,700);
        background.setTransparency(alpha);
        setBackground(background);
        //screen.fadeIn();
    }
    private int tmp=0;
    private boolean first = true;
    public void act() {
        if (first){
            first=false;
            new SoundMaker();
            SoundMaker.playSound("intro");

        }
        fadeIn();
        if(info.pressed()) {
            Greenfoot.setWorld(new Tutorial());
        }
        if(button.pressed()) {
            if(tmp==0) {
                addObject(screen,(-1300),(-1300));
                screen.fadeIn();
            }
            tmp++;
            if (tmp<50){
                if (100-tmp*4>0){
                    SoundMaker.volume(100-tmp*3);
                }
                else{
                    SoundMaker.volume(0);
                }
            }
            else{
                if (tmp==50){
                    SoundMaker.stopAll();
                    SoundMaker.playSound("ambience");
                }
                else{
                    if ((tmp-50)*4<100){
                        SoundMaker.volume((tmp-50)*3);
                    }
                    else{
                        SoundMaker.volume(80);
                    }
                }
            }
            
            if(tmp==100) {
                Greenfoot.setWorld(new Level0());
            }
        }
    }

    private void fadeIn() {
        //showStartButton();
        if (alpha < 254) {
            alpha += 2;
            background.setTransparency(alpha);
            setBackground(background);
        } else if (!showButton) {
            showStartButton();
        }
    }

    private void showStartButton() {
        info=new InfoButton();
        button=new StartButton();
        addObject(info,1200,80);
        addObject(button, getWidth()/2, getHeight()/2 + 100);
        showButton = true;
    }
}


