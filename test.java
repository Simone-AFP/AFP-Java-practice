import cinese.ordineOnline;
import cinese.ordineTavolo;
import cinese.ristoranteCinese;

public class test {

    public static void main(String[] args) {
        ristoranteCinese ristorante = new ristoranteCinese();
        ordineOnline ordine1 = new ordineOnline(1, "Via Roma 10", 5.0, true, 1);
        ordineTavolo ordine2 = new ordineTavolo(2, 5, 2);

        ristorante.aggiungiOrdineOnline(ordine1);
        ristorante.aggiungiOrdineTavolo(ordine2);

        System.out.println("Ordine trovato: " + ristorante.trovaOrdine(1));
        System.out.println("Ordine trovato: " + ristorante.trovaOrdine(2));

        ristorante.serviOrdine(1);
        System.out.println("Ordine eseguito: " + ristorante.trovaOrdineEseguito(1));

        ristorante.aggiungiOrdineOnline(ordine1);
        ristorante.aggiungiOrdineTavolo(ordine2);
        
        System.out.println("Ordine trovato: " + ristorante.trovaOrdine(0));
        System.out.println("Ordine eseguito: " + ristorante.trovaOrdineEseguito(1));

        System.out.println("Ordini con priorità <= 1: " + ristorante.getAllWithinPriority(1));

        ristorante.serviOrdine(2);

        System.out.println("Incasso totale: " + ristorante.getIncassoTotale());
        System.out.println("Ordini da eseguire: " + ristorante.getOrdiniDaEseguire());
        System.out.println("Ordini eseguiti: " + ristorante.getOrdiniEseguiti());

        ristorante.aggiornaIncassoTotale(10.0);
    }
}