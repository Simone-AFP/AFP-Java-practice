public class test {

    public static void main(String[] args) {
        bike prova1 = new bike("Bianchi", "running", 2020, 54, 0);
        muscolarBike prova2 = new muscolarBike("Olimpia", "crosscountry", 2021, 56, 0, 2, 10);
        eBike prova3 = new eBike("Cube", "enduro", 2024, 54, 0, "Bosch", 250, 600);

        System.out.print(prova1.toString());
        System.out.print(prova2.toString());
        System.out.print(prova3.toString());

        rental rental = new rental();

        rental.addMuscolarBike(prova2);
        rental.addEBike(prova3);
        rental.rentBike(prova2);

        System.out.println(rental.findAvailableBike("muscolar"));
        System.out.println(rental.findRentedBike("eBike"));
        System.out.println(rental.getAllWithinYear(2021));
        rental.printAvailableBikes();
        rental.printRentedBikes();
    }
}