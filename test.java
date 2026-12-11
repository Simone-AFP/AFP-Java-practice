import exam.hardwareRepair;
import exam.repairTicket;
import exam.softwareRepair;
import exam.repairShop;

public class test {

    public static void main(String[] args) {
        repairTicket ticket1 = new repairTicket("John Doe", "Laptop", 5, 2.5, "Technician A", 50.0);
        
        repairTicket ticket2 = new repairTicket();
        ticket2.setCustomer("Jane Smith");
        ticket2.setDevice("Smartphone");
        ticket2.setPriority(3);
        ticket2.setHours(1.5);
        ticket2.setTechnician("Technician B");
        ticket2.setHourlyRate(60.0);

        System.out.println(ticket1.toString());
        System.out.println(ticket2.toString());

        hardwareRepair hardwareTicket = new hardwareRepair("Alice Johnson", "Desktop", 7, 3.0, "Technician C", 55.0, "Graphics Card", 200.0, false);
        hardwareRepair hardwareTicket2 = new hardwareRepair();
        System.out.println(hardwareTicket.toString());

        softwareRepair softwareTicket = new softwareRepair("Bob Williams", "Tablet", 4, 2.0, "Technician D", 45.0, "Windows 10", true, 150.0);
        softwareRepair softwareTicket2 = new softwareRepair();
        System.out.println(softwareTicket.toString());

        repairShop shop = new repairShop();
        shop.addHardwareRepair(hardwareTicket);
        shop.addHardwareRepair(hardwareTicket2);
        shop.addSoftwareRepair(softwareTicket);
        shop.addSoftwareRepair(softwareTicket2);
        shop.completeRepair(hardwareTicket.getId());

        repairTicket foundTicket = shop.findPending(hardwareTicket.getId());
        if (foundTicket != null) {
            System.out.println("Found pending ticket: " + foundTicket.toString());
        } else {
            System.out.println("Pending ticket not found.");
        }

        repairTicket foundCompletedTicket = shop.findCompleted(hardwareTicket.getId());
        if (foundCompletedTicket != null) {
            System.out.println("Found completed ticket: " + foundCompletedTicket.toString());
        } else {
            System.out.println("Completed ticket not found.");
        }

        // DONE println ArrayList<repairTicket> returned by getAllWithinPriority(p1, p2) method in class repairShop
        int p1 = 3;
        int p2 = 7;
        System.out.println("Tickets within priority range " + p1 + " to " + p2 + ":");
        for (repairTicket ticket : shop.getAllWithinPriority(p1, p2)) {
            System.out.println(ticket.toString());
        }

        System.out.println("Cost of hardware ticket: " + hardwareTicket.getCost());
        System.out.println("Cost of software ticket: " + softwareTicket.getCost());

        System.out.println("Total revenue: " + shop.getRevenue());

        shop.printPending();
        shop.printCompleted();
    }
}