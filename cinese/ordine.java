package cinese;

import java.util.ArrayList;
import cinese.pietanza;

public class ordine implements Comparable<ordine>, Cloneable {
    private int id;
    private ArrayList<pietanza> pietanze;
    private int priority;

    public ordine() {

    }
    public ordine(int id, ArrayList<pietanza> pietanze, int priority) {
        this.id = id;
        this.pietanze = pietanze;
        this.priority = priority;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setPietanze(ArrayList<pietanza> pietanze) {
        this.pietanze = pietanze;
    }
    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getId() {
        return id;
    }
    public ArrayList<pietanza> getPietanze() {
        return pietanze;
    }
    public int getPriority() {
        return priority;
    }

    @Override
    public int compareTo(ordine arg0) {
        if (this.getPriority() < arg0.getPriority()) {
            return -1;
        } else if (this.getPriority() > arg0.getPriority()) {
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
        ordine other = (ordine) obj;
        return id == other.id && priority == other.priority && pietanze.equals(other.pietanze);
    }

    @Override
    public int hashCode() {
        int result = Integer.hashCode(id);
        result = 31 * result + pietanze.hashCode();
        result = 31 * result + Integer.hashCode(priority);
        return result;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Ordine ID: ").append(id).append("\n");
        sb.append("Priority: ").append(priority).append("\n");
        sb.append("Pietanze:\n");
        for (pietanza p : pietanze) {
            sb.append(p.toString()).append("\n");
        }
        return sb.toString();
    }
}
