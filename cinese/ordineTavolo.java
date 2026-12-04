package cinese;

public class ordineTavolo extends ordine {
    private int tableNumber;

    public ordineTavolo() {
        super();
    }
    public ordineTavolo(int id, int tableNumber, int priority) {
        super(id, null, priority);
        this.tableNumber = tableNumber;
    }

    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }
    public int getTableNumber() {
        return tableNumber;
    }

    @Override
    public int compareTo(ordine arg0) {
        if (arg0 instanceof ordineTavolo) {
            ordineTavolo other = (ordineTavolo) arg0;
            if (this.getPriority() < other.getPriority()) {
                return -1;
            } else if (this.getPriority() > other.getPriority()) {
                return 1;
            } else {
                return Integer.compare(this.getTableNumber(), other.getTableNumber());
            }
        } else {
            return super.compareTo(arg0);
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ordineTavolo other = (ordineTavolo) obj;
        return super.equals(other) && tableNumber == other.tableNumber;
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + Integer.hashCode(tableNumber);
        return result;
    }

    public String toString() {
        return "Ordine Tavolo [id=" + getId() + ", tableNumber=" + tableNumber + ", priority=" + getPriority() + "]";
    }
}
