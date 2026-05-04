public abstract class liste{
    protected abstract int longa();
    protected abstract boolean has(int n);
    protected abstract int somme();
    public String toString(){
        return("liste contient"+this.longa()+"elem");
    };
    public boolean isEmpty(){
        return this.size() == 0;
    };
    public int size(){
        return this.longa();
    };
    public boolean contains(int n) {
        return this.has(n);
    };
}

class cellule extends liste{
    private int val;
    private liste next;

    public cellule(int v, liste m){
    this.val=v;
    this.next=m;
    }

    @Override
    public int longa(){
        return 1+next.longa();
    }
    @Override
    public boolean has(int m){
        return (this.val==m)||next.has(m);
    }
    @Override
    protected int somme() {
        return this.val + next.somme();
    }
}

class vide extends liste{
    @Override
    public int longa(){
        return 0;
    }
    @Override
    public boolean has(int m){
        return false;
    }
    @Override
        protected int somme() {
        return 0;
    }
}