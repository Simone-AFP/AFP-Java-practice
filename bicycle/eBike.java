import java.util.Objects;

public class eBike extends bike {
    public String engineBrand;
    public int enginePower;
    public int batteryPower;

    public eBike() {
        super();
    }
    public eBike(String brand, String type, int year, int size, 
        int rentNum, String engineBrand, int enginePower, int batteryPower) {
            super(brand, type, year, size, rentNum);

            this.engineBrand = engineBrand;
            this.enginePower = checkEnginePower(enginePower);
            this.batteryPower = batteryPower;
    }

    public void setEngineBrand(String engineBrand) {
        this.engineBrand = engineBrand;
    }
    public void setEnginePower(int enginePower) {
        this.enginePower = checkEnginePower(enginePower);
    }
    public void setBatteryPower(int batteryPower) {
        this.batteryPower = batteryPower;
    }
    public String getEngineBrand() {
        return engineBrand;
    }
    public int getEnginePower() {
        return enginePower;
    }
    public int getBatteryPower() {
        return batteryPower;
    }

    private int checkEnginePower(int ePower) {
        if (ePower > 0 && ePower <= 250) {
            return ePower;
        } else {
            return 0;
        }
    }

    @Override
    public boolean equals(Object obj) {

        if (!super.equals(obj)) {
            return false;
        }

        eBike other = (eBike) obj;

        return enginePower == other.enginePower &&
               batteryPower == other.batteryPower &&
               Objects.equals(engineBrand, other.engineBrand);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(),
                            engineBrand,
                            enginePower,
                            batteryPower);
    }

    public String toString() {
        return "eBike data:\n- id " + super.id + "\n- marca "+ super.brand + 
        "\n- tipo " + super.type + "\n- anno " + super.year + "\n- taglia "
        + super.size + "\n- numero noleggi " + super.rentNum + 
        "\n- marca motore " + engineBrand + "\n- potenza motore " 
        + enginePower + " W \n- potenza batteria " + batteryPower + " Wh";
    }
}