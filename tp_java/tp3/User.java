import java.util.ArrayList;
import java.util.List;

public class User {
    private String nom;
    private int numUtilisateur;
    private List<Integer> favoris;
    private CarteBancaire cb;
    private Subscription sub;
    private int dailyCount;

    public User(String nom, int num, CarteBancaire cb) {
        this.nom = nom;
        this.numUtilisateur = num;
        this.cb = cb;
        this.favoris = new ArrayList<>();
        this.sub = new FreeSubscription(); // Default
        this.dailyCount = 0;
    }

    public BanqueMusique.Sound demanderMorceau(int id) {
        return sub.ecouter(id, this);
    }

    public void sAbonner() { this.sub = new PremiumSubscription(); }
    public void seDesabonner() { this.sub = new FreeSubscription(); }

    public void reset() { this.dailyCount = 0; }
    public void facturerMensuel() { sub.facturer(this.cb); }

    // Helpers for Subscription classes
    int getCount() { return dailyCount; }
    void incrementCount() { dailyCount++; }
    
    public void ajouterFavori(int id) { favoris.add(id); }
}