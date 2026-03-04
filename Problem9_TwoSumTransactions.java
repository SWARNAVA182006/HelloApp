import java.util.*;

public class Problem9_TwoSumTransactions {

    public static void twoSum(int[] arr,int target){

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<arr.length;i++){

            int comp = target-arr[i];

            if(map.containsKey(comp)){
                System.out.println("Pair: "+comp+" "+arr[i]);
            }

            map.put(arr[i],i);
        }
    }

    public static void main(String[] args){

        int[] arr = {500,300,200};

        twoSum(arr,500);
    }
}