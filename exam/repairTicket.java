package exam;

import java.util.Objects;

public class repairTicket implements Comparable<repairTicket>, Cloneable {
    // Private unique ID - auto incremented
    private static int uniqueID = -1;
    private int id;
    private String customer;
    private String device;
    private int priority;
    private double hours;
    private String technician;
    private double hourlyRate;

    // Costructors with and without parameters
    public repairTicket() {
        this.id = ++uniqueID;
        this.customer = "n/a";
        this.device = "n/a";
        this.priority = 0;
        this.hours = 0;
        this.technician = "n/a";
        this.hourlyRate = 0;
    }
    public repairTicket(String customer, String device, int priority, double hours,
        String technician, double hourlyRate) 
    {
        this.id = ++uniqueID;
        this.customer = customer;
        this.device = device;
        this.priority = checkPriority(priority);
        this.hours = checkHours(hours);
        this.technician = technician;
        this.hourlyRate = checkHourlyRate(hourlyRate);
    }

    private int checkPriority(int priority) {
        if (priority >= 0 && priority <= 10) {
            return priority;
        }
        return 0;
    }
    private double checkHours(double hours) {
        if (hours > 0) {
            return hours;
        }
        return 0;
    }
    private double checkHourlyRate(double hourlyRate) {
        if (hourlyRate > 0) {
            return hourlyRate;
        }
        return 0;
    }

    // Setter and getter method
    public void setCustomer(String customer) {
        this.customer = customer;
    }
    public void setDevice(String device) {
        this.device = device;
    }
    public void setPriority(int priority) {
        this.priority = checkPriority(priority);
    }
    public void setHours(double hours) {
        this.hours = checkHours(hours);
    }
    public void setTechnician(String technician) {
        this.technician = technician;
    }
    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = checkHourlyRate(hourlyRate);
    }
    public int getId() {
        return this.id;
    }
    public String getCustomer() {
        return this.customer;
    }
    public String getDevice() {
        return this.device;
    }
    public int getPriority() {
        return this.priority;
    }
    public double getHours() {
        return this.hours;
    }
    public String getTechnician() {
        return this.technician;
    }
    public double getHourlyRate() {
        return this.hourlyRate;
    }

    // getCost method
    public double getCost() {
        return this.hours * this.hourlyRate;
    }

    // CompareTo method using only id
    @Override
    public int compareTo(repairTicket other) {
        return Integer.compare(this.id, other.id);
    }

    // Equals and hashCode methods using only id
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        repairTicket that = (repairTicket) obj;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // toString method using concatenation
    @Override
    public String toString() {
        return "RepairTicket: \n- ID: "
            + this.id + "\n- Customer: " 
            + this.customer + "\n- Device: " 
            + this.device + "\n- Priority: " 
            + this.priority + "\n- Hours: " 
            + this.hours + "\n- Technician: " 
            + this.technician + "\n- Hourly Rate: " 
            + this.hourlyRate + "\n- Cost: " + this.getCost()
            + "\n";
    }
}
