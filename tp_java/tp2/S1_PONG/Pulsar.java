import java.awt.Rectangle;
public class Pulsar extends Palet {
private int size = 10;
    private int step = 1; // 1 to grow, -1 to shrink
    
   public Pulsar(){
    super();
   }

    boolean sortie_x (int px){ return (px< (0+marge)) || (px>(320 - marge)) ; }
    boolean sortie_y (int py){ return (py< (0+marge)) || (py>(200 - marge)) ; }
  @Override
    public void deplace() {
        // 1. Let the parent handle the movement and bouncing logic
        super.deplace(); 
        
        // 2. Add the specific "Pulsar" behavior: change the size
        this.size += step;
        
        // Reverse direction if it gets too big or too small
        if (this.size > 30 || this.size < 5) {
            step = -step;
        }
    }
    @Override
    public Rectangle getRect() {
        // We use the coordinates from the parent (Palet) 
        // but the animated size from this class
        return new Rectangle(this.x, this.y, this.size, this.size);
    }
}
