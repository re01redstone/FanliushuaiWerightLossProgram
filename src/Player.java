import java.lang.Math.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Player {
    private final String[] ana={"先说结论","xxx同学,请你回答一下这个问题","是这样的","大家把上次的卷(三声)子拿出来","xinG","彳亍"};
    private int money;
    private int confidence;
    private double weight;
    ArrayList<Item> items;
    Player(int m, double w,int c) {
        money=m;
        weight=w;
        confidence=c;
        items=new ArrayList<>();
    }
    Player(){
        money=10000;
        weight=100.0;
        confidence=100;
        items=new ArrayList<>();
    }
    int getMoney() {
        return money;
    }
    void incMoney(int m) {
        money+=m;
    }
    int getConfidence() {
        return confidence;
    }
    void incConfidence(int c) {
        confidence+=c;
    }
    double getWeight() {
        return weight;
    }
    void incWeight(double w) {
        weight+=w;
    }
    private int basketball(){
        if(confidence<50){
            System.out.println("信心太低了,你懒得打篮球");
            return 0;
        }
        System.out.println("打篮球ing");
        weight*=0.99;
        System.out.println("打完篮球了,体重--");
        return 1;
    }
    private int running(){
        if(confidence<80){
            System.out.println("信心太低了,你懒得跑步");
            return 0;
        }
        System.out.println("跑步ing");
        weight*=0.98;
        confidence-=5;
        System.out.println("跑完步了,体重--,信心--");
        return 1;
    }
    private int eating(){
        System.out.println("吃饭ing");
        weight*=1.02;
        confidence*=1.08;
        money-=25;
        System.out.println("吃完饭了,体重++,信心++,金钱-25");
        return 1;
    }
    private int working(){
        System.out.println("讲AP CS ing");
        for(int i=0;i<3;i++){
            int ran=(int)(Math.random()*ana.length);
            System.out.println(ana[ran]);
            // 这几行没学,但是不是核心功能,应该无所谓
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.print("讲完了,");
        if(Math.random()<0.5){
            confidence+=5;
            System.out.print("信心++,");
        }
        money+=100;
        System.out.println("金钱+100");
        return 2;
    }
    private int training(){
        if(!Item.hasItem(items,"健身房会员卡")){
            System.out.println("你没有健身房会员卡,需花费80r,确认吗(y/n)");
            Scanner sc=new Scanner(System.in);
            if(sc.next().equals("y")){
                money-=80;
            }else {
                return 0;
            }
        }
        System.out.println("健身ing");
        weight*=0.95;
        System.out.println("健身完了,体重--");
        return 3;
    }
    public int doing(int phase){
        System.out.println("0.返回 1.打篮球 2.跑步 3.吃饭 4.工作 5.健身房");
        Scanner sc=new Scanner(System.in);
        int res=sc.nextInt();
        if(res==0){
            return 0;
        }else if(res==1){
            return basketball();
        }else if(res==2){
            return running();
        }else if(res==3){
            return eating();
        }else if(res==4){
            if(phase<2){
                System.out.println("时间好像不太够");
                return doing(phase);
            }
            return working();
        }else if(res==5){
            if(phase<3){
                System.out.println("时间好像不太够");
                return doing(phase);
            }
            return training();
        }else{
            return doing(phase);
        }
    }

}
