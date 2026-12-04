package cinese;

import java.util.ArrayList;

public class ristoranteCinese {
    private ArrayList<ordine> ordiniDaEseguire;
    private ArrayList<ordine> ordiniEseguiti;
    private double incassoTotale;

    public ristoranteCinese() {

    }
    public ristoranteCinese(ArrayList<ordine> ordiniDaEseguire, ArrayList<ordine> ordiniEseguiti, double incassoTotale) {
        this.ordiniDaEseguire = ordiniDaEseguire;
        this.ordiniEseguiti = ordiniEseguiti;
        this.incassoTotale = incassoTotale;
    }

    public void aggiungiOrdineOnline(ordineOnline ordine) {
        ordiniDaEseguire.add(ordine);
    }
    public void aggiungiOrdineTavolo(ordineTavolo ordine) {
        ordiniDaEseguire.add(ordine);
    }

    public String trovaOrdine(int id) {
        for (ordine o : ordiniDaEseguire) {
            if (o.getId() == id) {
                return o.toString();
            }
        }
        return "Ordine non trovato.";
    }
    public String trovaOrdineEseguito(int id) {
        for (ordine o : ordiniEseguiti) {
            if (o.getId() == id) {
                return o.toString();
            }
        }
        return "Ordine non trovato.";
    }

    // Get all within 
    public ArrayList<ordine> getAllWithinPriority(int priority) {
        ArrayList<ordine> result = new ArrayList<ordine>();
        for (ordine o : ordiniDaEseguire) {
            if (o.getPriority() <= priority) {
                result.add(o);
            }
        }
        return result;
    }

    public void serviOrdine(int id) {
        for (ordine o : ordiniDaEseguire) {
            if (o.getId() == id) {
                ordiniDaEseguire.remove(o);
                ordiniEseguiti.add(o);
                if (o instanceof ordineOnline) {
                    ordineOnline onlineOrder = (ordineOnline) o;
                    incassoTotale += onlineOrder.getSurplus();
                }
                return;
            }
        }
    }

    // Get cost
    public double getIncassoTotale() {
        return incassoTotale;
    }
    // Get to serve
    public ArrayList<ordine> getOrdiniDaEseguire() {
        return ordiniDaEseguire;
    }
    // Get served
    public ArrayList<ordine> getOrdiniEseguiti() {
        return ordiniEseguiti;
    }

    public void aggiornaIncassoTotale(double amount) {
        incassoTotale += amount;
    }
}
