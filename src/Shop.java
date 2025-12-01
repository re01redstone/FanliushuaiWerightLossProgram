import java.util.ArrayList;
import java.util.Scanner;

public class Shop {
    private ArrayList<Item> allItems;
    private boolean effect;
    public Shop(){
        allItems = new ArrayList<>();
        allItems.add(new Item("减肥药",50,"接下来3天,每一天结算时额外减少当日减下体重的3%",true));
        allItems.add(new Item("健身房会员卡",300,"免费去健身房"));
        allItems.add(new Item("无糖可乐",25,"信心+10",true));
        allItems.add(new Item("体重秤",100,"显示每日体重"));
        effect=false;
    }
    public boolean getEffect() {
        return effect;
    }
    public void refresh(){
        for(Item i:allItems){
            if(i.getConsume()&&!i.getAvailable()){
                i.setAvailable(true);
                i.setCost((int)(i.getCost()*1.25));
            }
        }
    }
    public ArrayList<Item> getItems(){
        ArrayList<Item> list = new ArrayList<>();
        for(Item i:allItems){
            if(i.getAvailable()){
                list.add(i);
            }
        }
        return list;
    }
    public void purchase(Player p,String name){
        int targetIdx=0;
        Item target=null;
        for(int idx=0;idx<allItems.size();idx++){
            Item i=allItems.get(idx);
            if(i.getName().equals(name)){
                target=i;
                targetIdx=idx;
                break;
            }
        }
        if(target.getCost()>p.getMoney()){
            System.out.println("你买不起");
            return;
        }
        p.items.add(target);
        p.incMoney(-target.getCost());
        allItems.get(targetIdx).setAvailable(false);
    }
    public void use(Player p,String name){
        int targetIdx=0;
        Item target=null;
        for(int idx=0;idx<p.items.size();idx++){
            Item i=p.items.get(idx);
            if(i.getName().equals(name)){
                target=i;
                targetIdx=idx;
                break;
            }
        }
        if(target.getConsume()){
            if(target.getName().equals("无糖可乐")){
                p.incConfidence(10);
            }else if(target.getName().equals("减肥药")){
                if(effect){
                    System.out.println("该道具当前生效中,不可使用");
                    return;
                }
                effect=true;
            }
            System.out.println("使用成功");
            p.items.remove(targetIdx);
        }else{
            System.out.println("该道具不可以使用");
            return;
        }

    }
    public void shopping(Player p){
        ArrayList<Item> list = getItems();
        Scanner sc = new Scanner(System.in);
        System.out.println("序号\t名称\t价格\t说明");
        for(int idx=0;idx<getItems().size();idx++){
            // list.add(getItems().get(idx));
            System.out.println(idx+1+"\t"+getItems().get(idx).getName()+"\t"+getItems().get(idx).getCost()+"\t"+getItems().get(idx).getInstruction());
        }
        System.out.println("0.返回");
        int res=sc.nextInt();
        if(res==0){
            return;
        }else if(res<=list.size()){
            purchase(p,list.get(res-1).getName());
        }else{
            shopping(p);
        }
    }
    public void using(Player p){
        ArrayList<Item> list = new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("序号\t名称\t说明");
        for(int idx=0;idx<p.items.size();idx++){
            if(p.items.get(idx).getConsume()){
                list.add(p.items.get(idx));
            }
        }
        for(int idx=0;idx<p.items.size();idx++){
            if(p.items.get(idx).getConsume()){
                System.out.println(idx+1+"\t"+list.get(idx).getName()+"\t"+list.get(idx).getInstruction());
            }
        }
        System.out.println("0.返回");
        int res=sc.nextInt();
        if(res==0){
            return;
        }else if(res<=list.size()){
            use(p,list.get(res-1).getName());
        }else{
            using(p);
        }
    }
}
