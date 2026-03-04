import java.util.*;

class DNSEntry{
    String ip;
    long expiry;

    DNSEntry(String ip,long ttl){
        this.ip = ip;
        this.expiry = System.currentTimeMillis() + ttl;
    }
}

public class Problem3_DNSCache {

    HashMap<String,DNSEntry> cache = new HashMap<>();

    public void add(String domain,String ip,long ttl){
        cache.put(domain,new DNSEntry(ip,ttl));
    }

    public String resolve(String domain){

        DNSEntry entry = cache.get(domain);

        if(entry==null)
            return "Cache MISS";

        if(System.currentTimeMillis()>entry.expiry){
            cache.remove(domain);
            return "Expired";
        }

        return entry.ip;
    }

    public static void main(String[] args){

        Problem3_DNSCache dns = new Problem3_DNSCache();

        dns.add("google.com","172.217.14.206",5000);

        System.out.println(dns.resolve("google.com"));
    }
}