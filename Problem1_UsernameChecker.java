import java.util.*;

public class Problem1_UsernameChecker {

    HashMap<String,Integer> users = new HashMap<>();
    HashMap<String,Integer> attempts = new HashMap<>();

    public boolean checkAvailability(String username){
        attempts.put(username, attempts.getOrDefault(username,0)+1);
        return !users.containsKey(username);
    }

    public void registerUser(String username, int id){
        users.put(username,id);
    }

    public List<String> suggestAlternatives(String username){
        List<String> suggestions = new ArrayList<>();

        for(int i=1;i<=3;i++){
            suggestions.add(username + i);
        }

        suggestions.add(username.replace("_","."));

        return suggestions;
    }

    public String getMostAttempted(){

        String maxUser="";
        int max=0;

        for(String key : attempts.keySet()){
            if(attempts.get(key)>max){
                max = attempts.get(key);
                maxUser = key;
            }
        }

        return maxUser;
    }

    public static void main(String[] args){

        Problem1_UsernameChecker obj = new Problem1_UsernameChecker();

        obj.registerUser("john_doe",1);

        System.out.println(obj.checkAvailability("john_doe"));
        System.out.println(obj.checkAvailability("jane_smith"));

        System.out.println(obj.suggestAlternatives("john_doe"));
    }
}