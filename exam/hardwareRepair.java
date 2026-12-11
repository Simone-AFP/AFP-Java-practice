package exam;

public class hardwareRepair extends repairTicket {
    private String part;
    private double partCost;
    private boolean warranty;

    // Costructors with and without parameters
    public hardwareRepair() {
        super();
        this.part = "n/a";
        this.partCost = 0;
        this.warranty = true;
    }
    public hardwareRepair(String customer, String device, int priority, double hours,
        String technician, double hourlyRate, String part, double partCost, boolean warranty) 
    {
        super(customer, device, priority, hours, technician, hourlyRate);
        this.part = part;
        this.partCost = checkPartCost(partCost);
        this.warranty = warranty;
    }

    private double checkPartCost(double partCost) {
        if (partCost > 0) {
            return partCost;
        }
        return 0;
    }

    // Setter and getter methods
    public void setPart(String part) {
        this.part = part;
    }
    public void setPartCost(double partCost) {
        this.partCost = checkPartCost(partCost);
    }
    public void setWarranty(boolean warranty) {
        this.warranty = warranty;
    }
    public String getPart() {
        return this.part;
    }
    public double getPartCost() {
        return this.partCost;
    }
    public boolean getWarranty() {
        return this.warranty;
    }

    // getCost method
    public double getCost() {
        double cost = 0;
        cost += super.getCost();
        cost += this.partCost;
        return cost;
    }

    // CompareTo method only using id
    public int compareTo(hardwareRepair other) {
        return Integer.compare(super.getId(), other.getId());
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
        hardwareRepair other = (hardwareRepair) obj;
        return super.getId() == other.getId();
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(super.getId());
    }

    // toString method using concatenation
    @Override
    public String toString() {
        return "HardwareRepair: \n- ID: "
            + super.getId() + "\n- Customer: " 
            + super.getCustomer() + "\n- Device: " 
            + super.getDevice() + "\n- Priority: " 
            + super.getPriority() + "\n- Hours: " 
            + super.getHours() + "\n- Technician: " 
            + super.getTechnician() + "\n- Hourly Rate: " 
            + super.getHourlyRate() + "\n- Part: " 
            + this.part + "\n- Part Cost: " 
            + this.partCost + "\n- Warranty: " 
            + this.warranty + "\n- Cost: " + this.getCost()
            + "\n";
    }
}
