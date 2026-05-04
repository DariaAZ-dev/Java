public class test{
    public static void main(String[] args){
        // 1. Create a list: [5, 2]
        // We start with a Vide, wrap it in a Cellule(2), then wrap that in a Cellule(5)
        liste maListe = new cellule(5, new cellule(2, new vide()));

        // 2. Test toString (which calls your long() method)
        // This should print: "Liste contient 2 elem"
        System.out.println("Test Affichage: " + maListe.toString());

        // 3. Test size / isEmpty
        System.out.println("La liste est vide ? " + maListe.isEmpty()); // Should be false
        System.out.println("Taille de la liste: " + maListe.size());     // Should be 2

        // 4. Test contains (has)
        int cible = 2;
        if (maListe.contains(cible)) {
            System.out.println("Le nombre " + cible + " est bien dans la liste !");
        } else {
            System.out.println("Erreur: " + cible + " n'a pas été trouvé.");
        }

        // 5. Test with a number not in the list
        System.out.println("Contient 10 ? " + maListe.contains(10)); // Should be false
    }
}