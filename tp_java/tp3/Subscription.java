// Subscription.java
public interface Subscription {
    BanqueMusique.Sound ecouter(int id, User u);
}

class FreeSubscription implements Subscription {
    private static final int MAX_FREE = 3;

    @Override
    public BanqueMusique.Sound ecouter(int id, User user) {
        if (user.getCount() < MAX_FREE) {
            user.incrementCount();
            try {
                BanqueMusique.Sound s = BanqueMusique.getFile(id);
                return BanqueMusique.ajoutePublicite(s); // Free users get ads
            } catch (Forbidden e) {
                System.err.println("Morceau interdit dans votre pays.");
                return null;
            }
        }
        System.out.println("Limite atteinte. Passez au Premium !");
        return null;
    }

    @Override
    public void facturer(CarteBancaire cb) {
        // Nothing to pay for free users
    }
}

class PremiumSubscription implements Subscription {
    private static final int MONTHLY_FEE = 10;

    @Override
    public BanqueMusique.Sound ecouter(int id, User user) {
        try {
            return BanqueMusique.getFile(id); // Direct access
        } catch (Forbidden e) {
            return null;
        }
    }

    @Override
    public void facturer(CarteBancaire cb) {
        if (!cb.paye(MONTHLY_FEE)) {
            System.err.println("Transaction échouée pour la facturation mensuelle.");
        }
    }
}