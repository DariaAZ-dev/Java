import java.util.ArrayList;
import java.util.List;

public class Utilisateur {
    private String nom;
    private int id;
    private List<Integer> favoris;
    private Abonnement abonnement; // The current state of the subscription

    // Variables set as public static so they can be modified in the future 
    public static int MAX_ECOUTES = 3;
    public static int TARIF_MENSUEL = 10;

    public Utilisateur(String nom, int id) {
        this.nom = nom;
        this.id = id;
        this.favoris = new ArrayList<>();
        this.abonnement = new Gratuit(); // Defaults to free tier 
    }

    public String getNom() { 
        return nom; 
    }

    // Allows a user to establish a list of favorite songs [cite: 12]
    public void ajouterFavori(int idMorceau) {
        if (!favoris.contains(idMorceau)) {
            favoris.add(idMorceau);
        }
    }

    // User can upgrade to premium at any time [cite: 15]
    public void devenirPremium(CarteBancaire cb) {
        this.abonnement = new Premium(cb);
    }

    // Premium user can cancel and go back to free tier at any time [cite: 16]
    public void devenirGratuit() {
        this.abonnement = new Gratuit();
    }

    // Listens to a song based on the integer ID [cite: 10, 11]
    public BanqueMusique.Sound ecouter(int idMorceau) throws Forbidden {
        return abonnement.ecouter(idMorceau);
    }

    // Resets the listen count [cite: 24]
    public void reset() {
        abonnement.reset();
    }

    // Processes monthly billing
    public void payer() {
        abonnement.payer();
    }

    // =========================================================================
    // INNER ABSTRACT CLASS & IMPLEMENTATIONS (Fulfills TP core concepts) 
    // =========================================================================

    private abstract class Abonnement {
        abstract BanqueMusique.Sound ecouter(int idMorceau) throws Forbidden;
        abstract void payer();
        abstract void reset();
    }

    // --- FREE TIER ---
    private class Gratuit extends Abonnement {
        private int ecoutesJour = 0;

        @Override
        BanqueMusique.Sound ecouter(int idMorceau) throws Forbidden {
            // Limits to a specific number of songs per day [cite: 13]
            if (ecoutesJour < MAX_ECOUTES) {
                ecoutesJour++;
                // Let's use the provided advertising method for free users!
                return BanqueMusique.ajoutePublicite(BanqueMusique.getFile(idMorceau));
            } else {
                System.out.println("Limite atteinte pour " + nom + " (" + MAX_ECOUTES + " morceaux).");
                return null;
            }
        }

        @Override
        void payer() {
            // Free users don't pay anything
        }

        @Override
        void reset() {
            ecoutesJour = 0;
        }
    }

    // --- PREMIUM TIER ---
    private class Premium extends Abonnement {
        private CarteBancaire cb;

        public Premium(CarteBancaire cb) {
            this.cb = cb;
        }

        @Override
        BanqueMusique.Sound ecouter(int idMorceau) throws Forbidden {
            // Unlimited listening, directly fetching the file [cite: 14]
            return BanqueMusique.getFile(idMorceau);
        }

        @Override
        void payer() {
            // Bills 10 euros to the user's card [cite: 18]
            boolean succes = cb.paye(TARIF_MENSUEL);
            if (!succes) {
                // Must report failed transactions [cite: 19]
                System.out.println("Échec du paiement de " + TARIF_MENSUEL + "€ pour l'utilisateur " + nom);
            }
        }

        @Override
        void reset() {
            // Premium has unlimited listens, so nothing needs to be reset
        }
    }
}