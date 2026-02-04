public class PopulationGrowth {
    public static void main(String[] args) {

        int population = 100000;
        int year = 0;

        while (population < 200000) {
            year++;
            population += population * 0.05;
            System.out.println("Year " + year + ": " + population);
        }

        System.out.println("It will take " + year + " years to double.");
    }
}