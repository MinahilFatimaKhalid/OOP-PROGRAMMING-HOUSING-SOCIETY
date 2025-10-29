import java.util.Random;

public class CityHousingDemo {
    public static void main(String[] args) {
        CityHousing city = new CityHousing("Lahore Smart City", 2);
        System.out.println("=== CITY CREATED ===");
        System.out.println(city);

        System.out.println("=== CITY CHART ===");
        System.out.println(city.chart());

        city.bookPlot("society1", "block1", "0-3");
        city.bookPlot("society1", "block2", "1-2");
        city.cancelBooking("society1", "block1", "0-3");
        System.out.println("=== AFTER BOOKINGS ===");
        System.out.println(city);

        System.out.println("=== FIRST AVAILABLE ===");
        System.out.println(city.firstAvailable(PlotType.RES_1_KANAL));
        System.out.println(city.firstAvailable(PlotType.COMM_SHOP));

        System.out.println("=== LARGEST AREA ===");
        Plot[] biggest = city.largestArea();
        for (Plot p : biggest) System.out.println(p);

        city.addSociety(new Society("society3", 3));
        System.out.println("=== AFTER ADDING society3 ===");
        System.out.println(city);

        city.subtractSociety("society2");
        System.out.println("=== AFTER REMOVING society2 ===");
        System.out.println(city);

        Market m = new Market("Downtown Market", 5);
        m.bookShop(2);
        m.bookShop(4);
        m.cancelBooking(2);
        System.out.println("=== MARKET ===");
        System.out.println(m);

        Park park = new Park(1, Shape.TRAPEZOID, 20, 0, 30, 15, "Central Park");
        System.out.println("=== PARK ===");
        System.out.println(park + " Area: " + park.calculateArea());
    }
}






