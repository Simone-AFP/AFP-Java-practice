import java.util.Objects;

public class bike implements Comparable<bike>, Cloneable {
    private static Integer _id = -1; // static variable to keep track of the last assigned id
    public int id;
    public String brand;
    public String type;
    public int year;
    public int size;
    public int rentNum;

    public bike() {
        this.id = ++_id;
    }
    public bike(String brand, String type, int year, int size, int rentNum) {
        this.id = ++_id;
        this.brand = brand;
        this.type = type;
        this.year = checkYear(year);
        this.size = size;
        this.rentNum = checkRent(rentNum);
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void setType(String type) {
        this.type = type;
    }
    public void setYear(int year) {
        this.year = checkYear(year);
    }
    public void setSize(int size) {
        this.size = size;
    }
    public void setRentNum(int rentNum) {
        this.rentNum = checkRent(rentNum);
    }
    public String getBrand() {
        return this.brand;
    }
    public String getType() {
        return this.type;
    }
    public int getYear() {
        return this.year;
    }
    public int getSize() {
        return this.size;
    }
    public int getRentNum() {
        return this.rentNum;
    }

    private int checkYear(int year) {
        if (year >= 1817 && year <= 2026) {
            return year;
        } else {
            return 0;
        }
    }
    private int checkRent (int rentNum) {
        if (rentNum >= 0) {
            return rentNum;
        } else {
            return 0;
        }
    }

    @Override
    public int compareTo(bike other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        bike other = (bike) obj;

        return year == other.year &&
               size == other.size &&
               rentNum == other.rentNum &&
               Objects.equals(brand, other.brand) &&
               Objects.equals(type, other.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, type, year, size, rentNum);
    }

    public String toString() {
        return "Bike data:\n- id " + id + "\n- marca "+ brand + 
        "\n- tipo " + type + "\n- anno " + year + "\n- taglia "
         + size + "\n- numero noleggi " + rentNum;
    }
}