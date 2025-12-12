package music.business;

import java.io.Serializable;
import java.text.NumberFormat;

/**
 *
 * @author hassanzmn
 */
public class LineItem implements Serializable{

    private Product product;

    private int quantity;

    public LineItem() {
    }
    
    public double getTotal(){
        return quantity * product.getPrice();
    }
    
    public String getTotalCurrencyFormat(){
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        return currency.format(this.getTotal());
    }
    
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
    
}
