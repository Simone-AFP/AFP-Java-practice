import java.util.ArrayList;

public class rental {
    private ArrayList<bike> muscolarBikes;
    private ArrayList<bike> eBikes;

    public rental() {
        muscolarBikes = new ArrayList<bike>();
        eBikes = new ArrayList<bike>();
    }

    // addMuscolarBike
    public void addMuscolarBike(muscolarBike bike) {
        muscolarBikes.add(bike);
    }
    // addEBike
    public void addEBike(eBike bike) {
        eBikes.add(bike);
    }

    // findAvailableBike
    public bike findAvailableBike(String type) {
        if (type.equals("muscolar")) {
            for (bike b : muscolarBikes) {
                if (b.getRentNum() == 0) {
                    return b;
                }
            }
        } else if (type.equals("eBike")) {
            for (bike b : eBikes) {
                if (b.getRentNum() == 0) {
                    return b;
                }
            }
        }
        return null; // No available bike found
    }

    // findRentedBike
    public bike findRentedBike(String type) {
        if (type.equals("muscolar")) {
            for (bike b : muscolarBikes) {
                if (b.getRentNum() > 0) {
                    return b;
                }
            }
        } else if (type.equals("eBike")) {
            for (bike b : eBikes) {
                if (b.getRentNum() > 0) {
                    return b;
                }
            }
        }
        return null; // No rented bike found
    }

    // getAllWithinYear
    public ArrayList<bike> getAllWithinYear(int year) {
        ArrayList<bike> result = new ArrayList<bike>();
        for (bike b : muscolarBikes) {
            if (b.getYear() == year) {
                result.add(b);
            }
        }
        for (bike b : eBikes) {
            if (b.getYear() == year) {
                result.add(b);
            }
        }
        return result;
    }

    // rentBike
    public boolean rentBike(bike bike) {
        if (bike.getRentNum() == 0) {
            bike.setRentNum(1);
            return true; // Successfully rented
        }
        return false; // Bike is already rented
    }

    // printAvailableBikes
    public void printAvailableBikes() {
        System.out.println("Available Muscolar Bikes:");
        for (bike b : muscolarBikes) {
            if (b.getRentNum() == 0) {
                System.out.println(b);
            }
        }
        System.out.println("Available eBikes:");
        for (bike b : eBikes) {
            if (b.getRentNum() == 0) {
                System.out.println(b);
            }
        }
    }

    // printRentedBikes
    public void printRentedBikes() {
        System.out.println("Rented Muscolar Bikes:");
        for (bike b : muscolarBikes) {
            if (b.getRentNum() > 0) {
                System.out.println(b);
            }
        }
        System.out.println("Rented eBikes:");
        for (bike b : eBikes) {
            if (b.getRentNum() > 0) {
                System.out.println(b);
            }
        }
    }
}