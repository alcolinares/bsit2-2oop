package semifinal;

import java.util.ArrayList;

public class RideManager {

    private ArrayList<Ride> rides = new ArrayList<>();

    public void addRide(Ride r) {
        rides.add(r);
    }

    public int count() {
        return rides.size();
    }

    public void showAllTickets() {
        System.out.println("=== ALL TICKETS ===");
        for (Ride r : rides) {
            r.printTicket();
        }
    }

    // Searches for a passenger by name (case-insensitive)
    public Ride findRide(String name) {
        for (Ride r : rides) {
            if (r.getPassenger().equalsIgnoreCase(name)) {
                return r;
            }
        }
        return null;
    }

    public void showStudentDiscounts() {
        System.out.println("=== STUDENT DISCOUNTS ===");
        for (Ride r : rides) {
            if (r instanceof StudentDiscount) {
                System.out.println("  " + r.getPassenger() + " (" + r.vehicle() + ")");
                StudentDiscount s = (StudentDiscount) r;
                s.printDiscount();
            }
        }
    }

    public double totalSales() {
        double total = 0;
        for (Ride r : rides) {
            total += r.fare();
        }
        return total;
    }
}