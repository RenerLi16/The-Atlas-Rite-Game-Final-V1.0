import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;

/**
 * Write a description of class Level here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Level13 extends World
{
    int[] dx={(-1),0,1,0};
    int[] dy={0,1,0,(-1)};
    int mxsteps=4;
    //coordinate system: (x,y) for map, (y,x) for in game positions because fork Greenfoot coordinate system
    int[][] map = {
        {   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0},
        {   0,   0,  -1,   0,   0,  -2,   2,   0,   0,   0, 301,   0,   0,   0},
        {   0,   0,   0,   1,   0,   0,   2,   0,   0,   1,   0,   0,   0,   0},
        {   0,   0,   0,   0,   1,   0,   2,   0,   1,   0,   0,   0,   0,   0},
        {   0,   0,   0,   0,   0, 301, 300,   1,   0,   0,   0,   0,   0,   0},
        {   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0},
        {   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0},
    };
    int[][] pillar = {
        {   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0},
        {   0,   0,   1,   0,   0,   0,   0,   0,   0,   0,   1,   0,   0,   0},
        {   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0},
        {   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0},
        {   0,   0,   0,   0,   0,   0,   1,   0,   0,   0,   0,   0,   0,   0},
        {   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0},
        {   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0,   0},
    };
    ArrayList<Integer> moves = new ArrayList<Integer>();
    GreenfootImage darkBg;
    GreenfootImage litBg;
    GreenfootImage transition;
    int radius;
    int maxRadius;
    int centerX;
    int centerY;
    Player player;
    ButtonA ba=new ButtonA();
    ButtonB bb=new ButtonB();
    ButtonC bc=new ButtonC();
    GateA ga=new GateA();
    GateB gb=new GateB();
    Portal gp1;
    Portal gp2;
    Shadow shadow=new Shadow(0,1);
    boolean full;
    pair src=new pair(0,0);
    pair posga=new pair(0,0);
    pair posgb=new pair(0,0);
    Screen screen = new Screen();
    Exit exit=new Exit();
    public Level13() {  
        super(1300, 700, 1, false);
        darkBg = new GreenfootImage("1Night.png");
        darkBg.scale(1300,700);
        litBg = new GreenfootImage("b0.png");
        litBg.scale(1300,700);
        transition = new GreenfootImage(getWidth(), getHeight());
        radius = 0;
        maxRadius = 1300;
        setBackground(darkBg);
        //0 space
        //1 platform
        //2 ladder
        //-1 start
        //-2 end
        //100 buttonA
        //101 gateA
        //200 buttonB
        //201 gateB
        //300 buttonC
        //301 portal
        //addObject(new Ladder(100,200),0,0);
        for(int i=0;i<map.length;i++) {
            for(int j=0;j<map[0].length;j++) {
                if(pillar[i][j]==1) {
                    addObject(new Pillar(100,952),(j*100),(i*100+522));
                }
                if(map[i][j]==1) {
                    addObject(new Ground(100,100),getYpx(j),getXpx(i));
                } else if(map[i][j]==2) {
                    addObject(new Ladder(100,200),getYpx(j),getXpx(i)+50);
                } else if(map[i][j]==(-1)) {
                    addObject(new SpawnPoint(100,100),getYpx(j),getXpx(i));
                    //player=new Player(5,3);
                    src=new pair(i,j);
                } else if(map[i][j]==(-2)) {
                    exit=new Exit(100,100);
                    addObject(exit,getYpx(j),getXpx(i));
                    centerX=getYpx(j);
                    centerY=getXpx(i);
                } else if(map[i][j]==100) {
                    ba=new ButtonA(100,100,new pair(i,j));
                    addObject(ba,getYpx(j),getXpx(i));
                } else if(map[i][j]==(-101)) {
                    ga=new GateA(100,100);
                    addObject(ga,getYpx(j),getXpx(i));
                    posga=new pair(i,j);
                } else if(map[i][j]==200) {
                    bb=new ButtonB(100,100,new pair(i,j));
                    addObject(bb,getYpx(j),getXpx(i));
                } else if(map[i][j]==(-201)) {
                    gb=new GateB(100,100);
                    addObject(gb,getYpx(j),getXpx(i));
                    posgb=new pair(i,j);
                } else if(map[i][j]==300) {
                    bc=new ButtonC(100,100,new pair(i,j));
                    addObject(bc,getYpx(j),getXpx(i));
                } else if(map[i][j]==301 && gp1==null) {
                    gp1=new Portal(100,100);
                    addObject(gp1,getYpx(j),getXpx(i));
                } else if(map[i][j]==301 && gp2==null) {
                    gp2=new Portal(100,100);
                    addObject(gp2,getYpx(j),getXpx(i));
                }
            }
        }
        player=new Player(src.first,src.second);
        addObject(player,getYpx(src.second),getXpx(src.first));
        addObject(screen,(-1300),(-1300));
        showText("Level 13: Hello, Thank you, and now Goodbye.", 650, 50);
        new SoundMaker();
        screen.fadeOut();
    }
    private boolean paused=false;
    private int widencounter=0;
    private boolean success=false;
    private int tmp;
    private int shadowx;
    private int shadowy;
    private int mx=1000000007;
    private int fade=0;
    public void act() {
        mx=Math.min(mx,(mxsteps-moves.size()));
        showText("Steps Left to record: "+mx, 650, 100);
        int playerx=player.getPos().first;
        int playery=player.getPos().second;
        shadowx=shadow.getPos().first;
        shadowy=shadow.getPos().second;
        //System.out.println(player.getPos().first+" "+player.getPos().second);
        //System.out.println(player.getPos().equals(ba.getPos()));
        updateStatus();
        //If touching die
        //System.out.println(player.isMoving());
        if(!player.isMoving() && player.getPos().equals(shadow.getPos())) {
            showText("You collided with your past.", 650, 50);
            if(!paused) {
                //System.out.println("paused");
                pauseFor(40);
                paused=true;
                screen.fadeIn();
            }
            fade++;
            if(fade==100) {
                Greenfoot.setWorld(new Level13());
            }
        }
        if(!player.isMoving() && (player.getPos().first==0 || player.getPos().first==(6) || player.getPos().second==0 || player.getPos().second==11)) {
            showText("You are devoured by the Abyss.", 650, 50);
            if(!paused) {
                pauseFor(40);
                paused=true;
                screen.fadeIn();
            }
            fade++;
            if(fade==100) {
                Greenfoot.setWorld(new Level13());
            }
        }
        //Move Shadow
        tmp=getKey();
        //System.out.println(playerx+" "+playery);
        if(tmp!=(-1) && !player.isMoving()) {
            //System.out.println(playerx+" "+playery+" "+tmp+" "+getNextPos(playerx,playery,tmp).first+" "+getNextPos(playerx,playery,tmp).second);
            success=false;
            player.moveTo(getNextPos(playerx,playery,tmp));
            updateStatus();
            if(success) {
                //System.out.println(shadowx+" "+shadowy);
                moveShadow();
                updateStatus();
            }
        }
        if(!player.isMoving()) {
            shadow.moveTo(getFallPos(shadowx,shadowy));
            player.moveTo(getFallPos(playerx,playery));
            updateStatus();
        }


        //System.out.println(mxsteps+" "+moves.size()+" "+full);
        if(Greenfoot.isKeyDown("i")) {
            screen.fadeIn();
        } else if(Greenfoot.isKeyDown("o")) {
            screen.fadeOut();
        }
    }
    int timer=0;
    private boolean pause1=false;
    private boolean pause2=false;
    private boolean pause3=false;
    private boolean pause4=false;
    private boolean pause5=false;
    private boolean pause6=false;
    private boolean pause7=false;
    private boolean pause8=false;
    public void updateStatus() {
        //Text Sign
        if(!player.isMoving() && player.getPos().first==2 && player.getPos().second==3) {
            showText("I carried the weight of false burdens.", 650, 50);
            if(!pause1) {
                pauseFor(40);
                pause1=true;
            }
        }
        if(!player.isMoving() && player.getPos().first==3 && player.getPos().second==4) {
            showText("I bore the blame of nameless sins.", 650, 50);
            if(!pause2) {
                pauseFor(40);
                pause2=true;
            }
        }
        if(!player.isMoving() && player.getPos().first==1 && player.getPos().second==9) {
            showText("I walked with shadows not my own.", 650, 50);
            if(!pause3) {
                pauseFor(40);
                pause3=true;
            }
        }
        if(!player.isMoving() && player.getPos().first==2 && player.getPos().second==8) {
            showText("I bent beneath the yoke of silence.", 650, 50);
            if(!pause4) {
                pauseFor(40);
                pause4=true;
            }
        }
        if(!player.isMoving() && player.getPos().first==3 && player.getPos().second==7) {
            showText("I was the vessel of forgotten grief.", 650, 50);
            if(!pause5) {
                pauseFor(40);
                pause5=true;
            }
        }
        if(!player.isMoving() && player.getPos().first==4 && player.getPos().second==6) {
            showText("I was the mask for hidden wounds.", 650, 50);
            if(!pause6) {
                pauseFor(40);
                pause6=true;
            }
        }
        if(!player.isMoving() && player.getPos().first==4 && player.getPos().second==5) {
            showText("I was the echo of unspoken guilt.", 650, 50);
            if(!pause7) {
                pauseFor(40);
                pause7=true;
            }
        }
        if(!player.isMoving() && player.getPos().first==1 && player.getPos().second==5) {
            showText("I was the scapegoat of all sorrows.", 650, 50);
            if(!pause7) {
                pauseFor(40);
                pause7=true;
            }
        }
        //Button A
        if(player.getPos().equals(ba.getPos()) || shadow.getPos().equals(ba.getPos()) ) {
            ba.setPressed(true);
            ga.setFlag(true);
            map[posga.first][posga.second]=101;
        } else {
            ba.setPressed(false);
            ga.setFlag(false);
            map[posga.first][posga.second]=(-101);
        }
        //Button B
        if(player.getPos().equals(bb.getPos()) || shadow.getPos().equals(bb.getPos())) {
            bb.setPressed(true);
            gb.setFlag(true);
            map[posgb.first][posgb.second]=201;
        } else {
            bb.setPressed(false);
            gb.setFlag(false);
            map[posgb.first][posgb.second]=(-201);
        }
        //Button C
        if(player.getPos().equals(bc.getPos()) || shadow.getPos().equals(bc.getPos())) {
            bc.setPressed(true);
            gp1.setFlag(true);
            gp2.setFlag(true);
        } else {
            bc.setPressed(false);
        }
        // Portal swap logic
        boolean playerOnPortal = getInfo(player.getPos()) == 301;
        boolean shadowOnPortal = getInfo(shadow.getPos()) == 301;
        boolean portalActive = gp1.getFlag();
        if (playerOnPortal && shadowOnPortal && portalActive) {
            // Swap positions
            pair playerPos = player.getPos();
            pair shadowPos = shadow.getPos();
            player.setPos(shadowPos);
            shadow.setPos(playerPos);
            gp1.setFlag(false);
            gp2.setFlag(false);
        } else {
            // Player portal logic
            if (playerOnPortal && portalActive) {
                boolean flag=false;
                for (int i = 0; i < map.length; i++) {
                    for (int j = 0; j < map[0].length; j++) {
                        if (map[i][j] == 301 && !(player.getPos().equals(new pair(i, j)))) {
                            //System.out.println(player.getPos().first+" "+player.getPos().second+" "+i+" "+j);
                            player.setPos(new pair(i, j));
                            flag=true;
                            break;
                        }
                    }
                    if(flag) {
                        break;
                    }
                }
                gp1.setFlag(false);
                gp2.setFlag(false);
            }
            // Shadow portal logic
            if (shadowOnPortal && portalActive) {
                boolean flag=false;
                for (int i = 0; i < map.length; i++) {
                    for (int j = 0; j < map[0].length; j++) {
                        if (map[i][j] == 301 && !(shadow.getPos().equals(new pair(i, j)))) {
                            shadow.setPos(new pair(i, j));
                            flag=true;
                            break;
                        }
                    }
                    if(flag) {
                        break;
                    }
                }
                timer++;
                if(timer==64) {
                    removeObject(shadow);
                }
            }
        }
        //Exit
        if(getInfo(player.getPos())==(-2)) {
            exit.lightUp();
            updateLight();
            widencounter++;
            if (widencounter>=100) {
                showText("You: Farewell.", 650, 50);
                if(!paused) {
                    pauseFor(100);
                    paused=true;
                    screen.fadeIn();
                }
                fade++;
                if(fade==100) {
                    Greenfoot.setWorld(new Transition1());
                }
            }
        }
    }
    private boolean upPressed = false;
    private boolean downPressed = false;
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    public int getKey() {
        if (Greenfoot.isKeyDown("up")) {
            if (!upPressed) {
                upPressed = true;
                return 0;
            }
        } else {
            upPressed = false;
        }
        if (Greenfoot.isKeyDown("right")) {
            if (!rightPressed) {
                rightPressed = true;
                return 1;
            }
        } else {
            rightPressed = false;
        }
        if (Greenfoot.isKeyDown("down")) {
            if (!downPressed) {
                downPressed = true;
                return 2;
            }
        } else {
            downPressed = false;
        }
        if (Greenfoot.isKeyDown("left")) {
            if (!leftPressed) {
                leftPressed = true;
                return 3;
            }
        } else {
            leftPressed = false;
        }
        return (-1);
    }
    private void updateLight() {
        transition.clear();
        transition.drawImage(darkBg, 0, 0);
        GreenfootImage mask = new GreenfootImage(getWidth(), getHeight());
        mask.setColor(new Color(0, 0, 0, 0));
        mask.fill();
        mask.setColor(Color.WHITE);
        mask.fillOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
        for (int x = 0; x < getWidth(); x++) {
            for (int y = 0; y < getHeight(); y++) {
                if (mask.getColorAt(x, y).equals(Color.WHITE)) {
                    transition.setColorAt(x, y, litBg.getColorAt(x, y));
                }
            }
        }
        setBackground(transition);
        if (radius < maxRadius) {
            radius += 32;
        }
    }
    public void pauseFor(int frames) {
        Greenfoot.delay(frames);
    }
    public pair getNextPos(int x, int y, int dir) {
        if(dir==1 || dir==3) {
            success=true;
            y+=dy[dir];
        } else if(dir==0 && map[x-1][y]==2) {
            success=true;
            while(map[x-1][y]==2) { // This will work because the map has an empty frame around it consisting of all 0s
                x--;
            }
        } else if(dir==2 && map[x][y]==2) {
            success=true;
            while(map[x][y]==2) {
                x++;
            }
        }
        return new pair(x,y);
    }
    public pair getFallPos(int x, int y) {
        while(x<6 && map[x][y]<=0 && map[x][y]!=(-1) && map[x][y]!=(-2)) { // This will work because the map has a fixed size
            x++;
        }
        return new pair(x,y);
    }
    public void moveShadow() {
        shadowx=shadow.getPos().first;
        shadowy=shadow.getPos().second;
        if(!full) {
            moves.add(tmp);
            if(moves.size()==mxsteps) {
                full=true;
                shadow=new Shadow(src.first,src.second);
                shadowx=shadow.getPos().first;
                shadowy=shadow.getPos().second;
                removeObject(screen);
                addObject(shadow,getYpx(src.second),getXpx(src.first));
                addObject(screen,(-1300),(-1300));
            }
        } else {
            if(!moves.isEmpty()) {
                //System.out.println(getNextPos(shadowx,shadowy,moves.get(0)).first+" "+getNextPos(shadowx,shadowy,moves.get(0)).second+" "+moves.get(0));
                shadow.moveTo(getNextPos(shadowx,shadowy,moves.remove(0)));
            }
        }
    }
    public int getInfo(pair x) {
        return map[x.first][x.second];
    }
    private int getXpx(int x) {
        return (x*100);
    }
    private int getYpx(int y) {
        return (y*100);
    }
}