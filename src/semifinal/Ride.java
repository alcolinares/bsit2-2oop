package semifinal;

public abstract class Ride {

    private String passenger;
    private double km;

    public Ride(String passenger, double km) {
        this.passenger = passenger;
        this.km = km;
    }

    public String getPassenger() {
        return passenger;
    }

    public double getKm() {
        return km;
    }


    public abstract double fare();
    public abstract String vehicle();

    public void printTicket() {
        System.out.println("  ----------------------------");
        System.out.println("  Vehicle   : " + vehicle());
        System.out.println("  Passenger : " + passenger);
        System.out.printf("  Distance  : %.1f km%n", km);
        System.out.printf("  Fare      : PHP %.2f%n", fare());
    }


    public void printTicket(String note) {
        printTicket();
        System.out.println("  Note      : " + note);
    }
}