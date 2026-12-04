package cinese;

public class ordineOnline extends ordine {
    private String indirizzoConsegna;
    private double surplus;
    private boolean cash;

    public ordineOnline() {
        super();
    }
    public ordineOnline(int id, String indirizzoConsegna, double surplus, boolean cash, int priority) {
        super(id, null, priority);
        this.indirizzoConsegna = indirizzoConsegna;
        this.surplus = surplus;
        this.cash = cash;
    }

    public void setIndirizzoConsegna(String indirizzoConsegna) {
        this.indirizzoConsegna = indirizzoConsegna;
    }
    public void setSurplus(double surplus) {
        this.surplus = surplus;
    }
    public void setCash(boolean cash) {
        this.cash = cash;
    }

    public String getIndirizzoConsegna() {
        return indirizzoConsegna;
    }
    public double getSurplus() {
        return surplus;
    }
    public boolean isCash() {
        return cash;
    }

    @Override
    public int compareTo(ordine arg0) {
        if (arg0 instanceof ordineOnline) {
            ordineOnline other = (ordineOnline) arg0;
            if (this.getPriority() < other.getPriority()) {
                return -1;
            } else if (this.getPriority() > other.getPriority()) {
                return 1;
            } else {
                return Double.compare(this.getSurplus(), other.getSurplus());  
            }
        } else {
            return super.compareTo(arg0);
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        } else if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ordineOnline other = (ordineOnline) obj;
        return super.equals(other) && indirizzoConsegna.equals(other.indirizzoConsegna) && Double.compare(surplus, other.surplus) == 0 && cash == other.cash;
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + indirizzoConsegna.hashCode();
        result = 31 * result + Double.hashCode(surplus);
        result = 31 * result + Boolean.hashCode(cash);
        return result;
    }

    public String toString() {
        return "Ordine Online [id=" + getId() + ", indirizzoConsegna=" + indirizzoConsegna + ", surplus=" + surplus + ", cash=" + cash + ", priority=" + getPriority() + "]";
    }
}
