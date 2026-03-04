import java.util.*;

public class Problem8_ParkingLot {

    String[] spots = new String[10];

    public int park(String plate){

        int index = Math.abs(plate.hashCode())%spots.length;

        while(spots[index]!=null)
            index = (index+1)%spots.length;

        spots[index] = plate;

        return index;
    }

    public static void main(String[] args){

        Problem8_ParkingLot p = new Problem8_ParkingLot();

        System.out.println("Spot: "+p.park("ABC123"));
        System.out.println("Spot: "+p.park("XYZ999"));
    }
}