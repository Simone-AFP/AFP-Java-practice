package exam;

public class softwareRepair extends repairTicket {
    private String operatingSystem;
    private boolean dataRecovery;
    private double recoveryFee;

    // Costructors with and without parameters
    public softwareRepair() {
        super();
        this.operatingSystem = "n/a";
        this.dataRecovery = true;
        this.recoveryFee = 0;
    }
    public softwareRepair(String customer, String device, int priority, double hours,
        String technician, double hourlyRate, String operatingSystem, boolean dataRecovery, double recoveryFee) 
    {
        super(customer, device, priority, hours, technician, hourlyRate);
        this.operatingSystem = operatingSystem;
        this.dataRecovery = dataRecovery;
        this.recoveryFee = checkRecoveryFee(recoveryFee);
    }

    private double checkRecoveryFee(double recoveryFee) {
        if (recoveryFee > 0) {
            return recoveryFee;
        }
        return 0;
    }

    // Setter and getter methods
    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
    }
    public void setDataRecovery(boolean dataRecovery) {
        this.dataRecovery = dataRecovery;
    }
    public void setRecoveryFee(double recoveryFee) {
        this.recoveryFee = checkRecoveryFee(recoveryFee);
    }
    public String getOperatingSystem() {
        return this.operatingSystem;
    }
    public boolean getDataRecovery() {
        return this.dataRecovery;
    }
    public double getRecoveryFee() {
        return this.recoveryFee;
    }

    // getCost method
    public double getCost() {
        double cost = 0;
        cost += super.getCost();
        cost += this.recoveryFee;
        return cost;
    }

    // CompareTo method only using id
    public int compareTo(softwareRepair other) {
        return Integer.compare(this.getId(), other.getId());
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
        softwareRepair other = (softwareRepair) obj;
        return super.getId() == other.getId();
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(super.getId());
    }

    // toString method using concatenation
    @Override
    public String toString() {
        return "SoftwareRepair: \n- ID: "
            + super.getId() + "\n- Customer: " 
            + super.getCustomer() + "\n- Device: " 
            + super.getDevice() + "\n- Priority: " 
            + super.getPriority() + "\n- Hours: " 
            + super.getHours() + "\n- Technician: " 
            + super.getTechnician() + "\n- Hourly Rate: " 
            + super.getHourlyRate() + "\n- Operating System: " 
            + this.operatingSystem + "\n- Data Recovery: " 
            + this.dataRecovery + "\n- Recovery Fee: " 
            + this.recoveryFee + "\n- Cost: " + this.getCost()
            + "\n";
    }
}
