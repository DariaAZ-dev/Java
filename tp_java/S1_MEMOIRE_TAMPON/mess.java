class Message  {
// On utilise le type de l'interface (Sous-typage)
    private Langue a;

    // Le constructeur reçoit l'objet de l'extérieur (Injection)
    Message(Langue l) {
        this.a = l;
    }

    void print() {
        System.out.println(this.a.hello());
    }
}

