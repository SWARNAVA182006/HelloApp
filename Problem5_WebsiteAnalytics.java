import java.util.*;

public class Problem5_WebsiteAnalytics {

    HashMap<String,Integer> pageViews = new HashMap<>();

    public void processEvent(String url){

        pageViews.put(url,pageViews.getOrDefault(url,0)+1);
    }

    public void showStats(){

        for(String page:pageViews.keySet()){
            System.out.println(page+" : "+pageViews.get(page));
        }
    }

    public static void main(String[] args){

        Problem5_WebsiteAnalytics a = new Problem5_WebsiteAnalytics();

        a.processEvent("/news");
        a.processEvent("/news");
        a.processEvent("/sports");

        a.showStats();
    }
}