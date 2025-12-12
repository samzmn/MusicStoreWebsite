package music.business;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author hassanzmn
 */
public class Cart implements Serializable{

    public Cart() {
    }
    
    private List<LineItem> items;
    
    public void addItem(LineItem item){
        this.items.add(item);
    }
    
    public void removeItem(LineItem item){
        this.items.remove(item);
    }
    
    public List<LineItem> getItems() {
        return items;
    }

    public void setItems(List<LineItem> items) {
        this.items = items;
    }

}
