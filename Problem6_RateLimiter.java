import java.util.*;

public class Problem6_RateLimiter {

    HashMap<String,Integer> requests = new HashMap<>();

    int limit = 5;

    public boolean check(String client){

        int count = requests.getOrDefault(client,0);

        if(count>=limit)
            return false;

        requests.put(client,count+1);

        return true;
    }

    public static void main(String[] args){

        Problem6_RateLimiter r = new Problem6_RateLimiter();

        for(int i=0;i<7;i++)
            System.out.println(r.check("client1"));
    }
}