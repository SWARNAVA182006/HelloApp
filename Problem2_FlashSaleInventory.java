import java.util.*;

public class Problem2_FlashSaleInventory {

    HashMap<String,Integer> stock = new HashMap<>();
    Queue<Integer> waitingList = new LinkedList<>();

    public void addProduct(String product,int quantity){
        stock.put(product,quantity);
    }

    public void purchaseItem(String product,int userId){

        if(stock.get(product)>0){
            stock.put(product, stock.get(product)-1);
            System.out.println("Purchase Success. Remaining: "+stock.get(product));
        }
        else{
            waitingList.add(userId);
            System.out.println("Added to waiting list");
        }
    }

    public static void main(String[] args){

        Problem2_FlashSaleInventory obj = new Problem2_FlashSaleInventory();

        obj.addProduct("IPHONE15",2);

        obj.purchaseItem("IPHONE15",101);
        obj.purchaseItem("IPHONE15",102);
        obj.purchaseItem("IPHONE15",103);
    }
}