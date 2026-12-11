package exam;

import java.util.ArrayList;

public class repairShop {
    public ArrayList<repairTicket> pending = new ArrayList<>();
    public ArrayList<repairTicket> completed = new ArrayList<>();
    public double revenue;

    /* 
    public method addHardwareRepair() to pending
    add a hardwareRepair or ticketRepair passed as parameter
    DONE (addHardwareRepair(obj) in class test - main method)
    */
    public void addHardwareRepair(hardwareRepair obj) {
        pending.add(obj);
    }

    /* 
    public method addSoftwareRepair() to pending 
    add a softwareRepair or ticketRepair passed as parameter
    DONE (addSoftwareRepair(obj) in class test - main method)
    */
    public void addSoftwareRepair(softwareRepair obj) {
        pending.add(obj);
    }

    /* 
    public method findPending(id)
    return a repaitTicket object 
    DONE (println(toString(obj)) in class test - main method) 
    */
    public repairTicket findPending(int id) {
        for (repairTicket ticket : pending) {
            if (ticket.getId() == id) {
                return ticket;
            }
        }
        return null; // Return null if not found
    }

    /* 
    public method findCompleted(id)
    return a repaitTicket object 
    DONE (println(toString(obj)) in class test - main method) 
    */
    public repairTicket findCompleted(int id) {
        for (repairTicket ticket : completed) {
            if (ticket.getId() == id) {
                return ticket;
            }
        }
        return null; // Return null if not found
    }

    // public method getAllWithinPriority(p1, p2) return ArrayList<repairticket>
    public ArrayList<repairTicket> getAllWithinPriority(int p1, int p2) {
        ArrayList<repairTicket> result = new ArrayList<>();
        for (repairTicket ticket : pending) {
            if (ticket.getPriority() >= p1 && ticket.getPriority() <= p2) {
                result.add(ticket);
            }
        }
        return result;
    }

    /* 
    public method completeRepair() 
    moves object from pending to complete ArrayList
    call updateRevenue() whit the cost of the completed ticket as argument
    */
    public void completeRepair(int id) {
        repairTicket ticket = findPending(id);
        if (ticket != null) {
            pending.remove(ticket);
            completed.add(ticket);
            updateRevenue(ticket.getCost());
        }
    }

    /*  
    public method getCost(id)
    call getCost() method from repairTicket class or subclasses
    id of object from pending or completed list
    */
    public double getCost(int id) {
        repairTicket ticket = findPending(id);
        if (ticket == null) {
            ticket = findCompleted(id);
        }
        if (ticket != null) {
            return ticket.getCost();
        }
        return 0; // Return 0 if not found
    }

    // public method updateRevenue
    public void updateRevenue(double amount) {
        this.revenue += amount;
    }

    // public method getRevenue() return double
    public double getRevenue() {
        return this.revenue;
    }

    // public method printPending() println here
    public void printPending() {
        for (repairTicket ticket : pending) {
            System.out.println(ticket.toString());
        }
    }

    // public method printCompleted println here
    public void printCompleted() {
        for (repairTicket ticket : completed) {
            System.out.println(ticket.toString());
        }
    }
}
