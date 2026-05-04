public class AdresseElectronique {
    private String email;

    public AdresseElectronique(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    // Redéfinition de la méthode equals héritée de Object
    @Override
    public boolean equals(Object o) {
        // 1. Vérification d'identité (même référence mémoire)
        if (this == o) return true;
        // 2. Vérification de nullité et d'appartenance à la même classe
        if (o == null || getClass() != o.getClass()) return false;
        
        // 3. Cast (transtypage) et comparaison des attributs
        AdresseElectronique that = (AdresseElectronique) o;
        return email != null ? email.equals(that.email) : that.email == null;
    }

    // Redéfinition de hashCode (obligatoire si equals est redéfinie)
    @Override
    public int hashCode() {
        return email != null ? email.hashCode() : 0;
    }

    @Override
    public String toString() {
        return email;
    }
}