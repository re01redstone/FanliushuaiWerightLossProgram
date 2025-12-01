import java.util.ArrayList;

public class Item {
    private final String name;
    private int cost;
    String instruction;
    private boolean available;
    private final boolean consume;
    public Item(String n,int c,String in,boolean con){
        name=n;
        cost=c;
        instruction=in;
        available=true;
        consume=con;
    }
    public Item(String n,int c,String in) {
        name = n;
        cost = c;
        instruction = in;
        available = true;
        consume = false;
    }
    public void setCost(int c){
        cost=c;
    }
    public boolean getConsume(){
        return consume;
    }
    public boolean getAvailable(){
        return available;
    }
    public void setAvailable(boolean a){
        available=a;
    }
    public String getName(){
        return name;
    }
    public int getCost(){
        return cost;
    }
    public String getInstruction(){
        return instruction;
    }
    public static boolean hasItem(ArrayList<Item> list,String name){
        if(list.size()==0){
            return false;
        }
        for(Item i:list){
            if(i.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }
}
