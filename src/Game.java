import java.util.Scanner;

public class Game {
    private int days;
    private double goal;
    private int time;
    private Player player;
    private Shop shop;
    private double dweight=0;
    private int dmoney=0;
    private int dconfidence=0;
    public Game(double g,int t,int m, double w,int c) {
        days=1;
        goal=g;
        time=t;
        player=new Player(m,w,c);
        shop=new Shop();
    }
    public Game(){
        days=1;
        goal=80;
        time=20;
        player=new Player();
        shop=new Shop();
    }
    public int getDays() {
        return days;
    }
    public void instruction() {
        System.out.println("你是范刘师老帅,一名新纪元的CS老师,你下定决心减肥");
        System.out.println("你的目标是:在"+time+"天内从"+player.getWeight()+"kg减到" + goal + "kg!");
    }
    public void ending(boolean type){
        if(type){
            System.out.println("恭喜你,成功的在"+days+"天减到了" + goal + "kg!");
            System.out.println("结算动画.gif");
        }else{
            System.out.println("很遗憾,你没能在"+time+"天内减到"+goal+"kg");
            System.out.println("战败CG.gif");
        }
        System.out.println("===结算===");
        System.out.println("累计减少体重" + dweight);
        System.out.println("累计赚取金钱" + dmoney);
        System.out.println("累计增加信心" + dconfidence);
    }
    public void run(){
        System.out.println("===第"+days+"天===");
        if(Item.hasItem(player.items,"体重秤")){
            System.out.println("今日体重:"+player.getWeight()+"kg");
        }
        int phase=3;
        double beginWeight=player.getWeight();
        Scanner sc=new Scanner(System.in);
        while(phase>0){
            if(Item.hasItem(player.items,"手表")){
                System.out.println("当前时段:"+(3-phase)+"/3");
            }
            System.out.println("当前金钱:"+player.getMoney());
            System.out.println("当前信心:"+player.getConfidence());
            System.out.println("时间还早,你要干什么");
            System.out.println("1.商店 2.干点啥事 3.使用道具 4.睡觉(跳过当天)");
            int res=sc.nextInt();
            if(res==1){
                shop.shopping(player);
            }else if(res==2){
                double tmpWeight=player.getWeight();
                int tmpMoney=player.getMoney();
                int tmpConfidence=player.getConfidence();
                phase-=player.doing(phase);
                dweight+=Math.max(0.0,tmpWeight-player.getWeight());
                dmoney+=Math.max(0,player.getMoney()-tmpMoney);
                dconfidence+=Math.max(0,player.getConfidence()-tmpConfidence);
            }else if(res==3){
                shop.using(player);
            }else{
                System.out.println("你确定要跳过当天吗(y/n)");
                if(sc.next().equals("y")){
                    phase=0;
                }
            }
        }
        if(shop.getEffect()){
            player.incWeight(Math.min(0.0,beginWeight-player.getWeight())*0.03);
        }
        shop.refresh();
        days++;
        if(goal>=player.getWeight()){
            ending(true);
        }else if(days<=time){
            run();
        }else{
            ending(false);
        }

    }
    public static void main(String[] args) {
        System.out.println("===范刘帅减肥记===");
        System.out.println("1.开始游戏");
        System.out.println("2.自定义");
        Scanner sc=new Scanner(System.in);
        if(sc.nextInt()==1){
            Game game=new Game();
            game.instruction();
            game.run();
        }else{
            System.out.println("===自定义===");
            System.out.println("目标体重:");
            double g=sc.nextInt();
            System.out.println("截止时间:");
            int t=sc.nextInt();
            System.out.println("初始金钱:");
            int m=sc.nextInt();
            System.out.println("初始体重:");
            double w=sc.nextDouble();
            System.out.println("初始信心:");
            int c=sc.nextInt();
            Game game=new Game(g,t,m,w,c);
            game.instruction();
            game.run();
        }

    }
}