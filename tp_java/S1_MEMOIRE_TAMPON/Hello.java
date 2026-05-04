class Hello{
    public static void main(String[] arg) {
        // On crée l'objet concret
        Langue f = new French(); 
        
        
        // On l'injecte dans Message
        // Java accepte 'f' car French est un sous-type de Langue
         
        monMessage.print();
    }
}