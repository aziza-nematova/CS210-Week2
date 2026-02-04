import java.text.DecimalFormat;

public class Road {
    public static void main(String[] args) {
        Double perkm = 8.5/100;
        Integer distance = 570;
        Integer perlitr = 12500;
        Double fuel  = distance*perkm;
        Double cost = fuel*perlitr;
        DecimalFormat myFormatter = new DecimalFormat("###,###.###");
        String outfuel = myFormatter.format(fuel);
        String outcost = myFormatter.format(cost);
        System.out.println("Distance: "+distance);
        System.out.println("Fuel needed: "+outfuel);
        System.out.println("Total Cost: "+outcost);


    }
}