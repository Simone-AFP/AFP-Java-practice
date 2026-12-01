import java.util.Objects;

public class muscolarBike extends bike {
    public int nFrontGear;
    public int nBackGear;

    public muscolarBike() {
        super();
    }
    public muscolarBike(String brand, String type, int year, 
        int size, int rentNum, int nFrontGear, int nBackGear) {
            super(brand, type, year, size, rentNum);

            this.nFrontGear = checkFrontGear(nFrontGear);
            this.nBackGear = checkBackGear(nBackGear);
    }

    public void setFrontGear(int nFrontGear) {
        this.nFrontGear = checkFrontGear(nFrontGear);
    }
    public void setBackGear(int nBackGear) {
        this.nBackGear = checkBackGear(nBackGear);
    }
    public int getFrontGear() {
        return nFrontGear;
    }
    public int getBackGear() {
        return nBackGear;
    }

    private int checkFrontGear (int fGear) {
        if (fGear > 0 && fGear <= 4) {
            return fGear;
        } else {
            return 1;
        }
    }
    private int checkBackGear (int bGear) {
        if (bGear > 0 && bGear <= 13) {
            return bGear;
        } else {
            return 1;
        }
    }

     @Override
    public boolean equals(Object obj) {

        if (!super.equals(obj)) {
            return false;
        }

        muscolarBike other = (muscolarBike) obj;

        return nFrontGear == other.nFrontGear &&
               nBackGear == other.nBackGear;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(),
                            nFrontGear,
                            nBackGear);
    }


    public String toString() {
        return "muscolarBike data:\n- id " + super.id + "\n- marca "+ super.brand + 
        "\n- tipo " + super.type + "\n- anno " + super.year + "\n- taglia "
        + super.size + "\n- numero noleggi " + super.rentNum + 
        "\n- numero rapporti anteriori " + nFrontGear +
        "\n- numero rapporti posteriori " + nBackGear;
    }
}