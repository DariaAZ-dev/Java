import java.util.ArrayList;
import java.util.List;

public class Systeme {
    private List<Utilisateur> utilisateurs; // Manage a list of users [cite: 23]

    public Systeme() {
        this.utilisateurs = new ArrayList<>();
    }

    public void ajouterUtilisateur(Utilisateur u) {
        utilisateurs.add(u);
    }

    // Triggers payment for everyone (Free users do nothing, Premium gets billed) [cite: 34]
    public void payeTous() {
        for (Utilisateur u : utilisateurs) {
            u.payer(); 
        }
    }

    // Resets the daily listening count for all users [cite: 34]
    public void resetTous() {
        for (Utilisateur u : utilisateurs) {
            u.reset();
        }
    }
}