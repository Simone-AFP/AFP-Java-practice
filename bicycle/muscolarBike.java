public class muscolarBike extends bike {
    public int nFrontGear;
    public int nBackGear;

    public muscolarBike() {
        super();
    }
    @Overload
    public muscolarBike(String brand, String type, int year, 
        int size, int rentNum, int nFrontGear, int nBackGear) {
            super(brand, type, year, size, rentNum);

            this.nFrontGear = checkFrontGear(nFrontGear);
            this.nBackGear = checkBackGear(nBackGear);
    }

    public void setFrontGear(int nfrontGear) {
        this.nFrontGear = checkFrontGear(nFrontGear);
    }
    public void setBackGear(int nbackGear) {
        this.nBackGear = checkBackGear(nBackGear);
    }
    public int getFrontGear() {
        return nfrontGear;
    }
    public int getBackGear() {
        return nbackGear;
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

    public String toString() {
        return "Muscolar bike data:/n- id " + super.id + "/n- marca "+ super.brand + 
        "/n- tipo " + super.type + "/n- anno " + super.year + "/n- taglia "
        + super.size + "/n- numero noleggi " + super.rentNum + 
        "/n- numero rapporti anteriori " + nFrontGear + "/n- numero rapporti posteriori " 
        + nBackGear;
    }
}