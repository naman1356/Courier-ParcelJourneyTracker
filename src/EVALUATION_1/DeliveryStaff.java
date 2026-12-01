package EVALUATION_1;
import java.util.*;
import java.util.stream.*;
public class DeliveryStaff {
	
	String name;
    ArrayList<String> areas = new ArrayList<>();
    int parcelCount = 0;

    DeliveryStaff(String name, String... areaList) {
        this.name = name;
        for (String a : areaList) {
            areas.add(a);
        }
    }

    boolean supports(String destination) {
        return areas.contains(destination);
    }

}
