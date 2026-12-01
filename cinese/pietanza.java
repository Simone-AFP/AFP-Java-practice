package cinese;

import java.util.Objects;

public class pietanza implements Comparable<pietanza>, Cloneable {
    private String name;
    private int quantity;
    private double unitaryPrice;

    public pietanza() {

    }
    public pietanza(String name, int quantity, double unitaryPrice) {
        this.name = name;
        this.quantity = checkQuantity(quantity);
        this.unitaryPrice = checkUnitaryPrice(unitaryPrice);
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setQuantity(int quantity) {
        this.quantity = checkQuantity(quantity);
    }
    public void setUnitaryPrice(double unitaryPrice) {
        this.unitaryPrice = checkUnitaryPrice(unitaryPrice);
    }
    public String getName() {
        return name;
    }
    public int getQuantity() {
        return quantity;
    }
    public double getUnitaryPrice() {
        return unitaryPrice;
    }

    private int checkQuantity(int quantity) {
        if (quantity < 0) {
            return 0;
        } else {
            return quantity;
        }
    }
    private double checkUnitaryPrice(double unitaryPrice) {
        if (unitaryPrice < 0) {
            return 0;
        } else {
            return unitaryPrice;
        }
    }

    public double getTotalPrice() {
        return quantity * unitaryPrice;
    }

    @Override
    public int compareTo(pietanza arg0) {
        if (this.getTotalPrice() < arg0.getTotalPrice()) {
            return -1;
        } else if (this.getTotalPrice() > arg0.getTotalPrice()) {
            return 1;
        } else {
            return 0;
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
        pietanza other = (pietanza) obj;
        return name.equals(other.name) &&
               quantity == other.quantity &&
               unitaryPrice == other.unitaryPrice;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, quantity, unitaryPrice);
    }

    public String toString() {
        return "Pietanza: " + name + ", Quantity: " + quantity + ", Unitary Price: " + unitaryPrice;
    }
}
