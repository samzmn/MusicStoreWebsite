package music.business;

import java.io.Serializable;
import java.text.NumberFormat;
import java.util.Date;
import java.util.List;

/**
 *
 * @author hassanzmn
 */
public class Invoice implements Serializable {

    public Invoice() {
    }

    private User user;

    private List<LineItem> lineItems;

    private Date invoiceDate;

    private int invoiceNumber;
    
    public double getInvoiceTotal(){
        double total = 0;
        for(LineItem item: lineItems){
            total += item.getTotal();
        }
        return total;
    }
    
    public String getInvoiceTotalCurrencyFormat(){
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        return currency.format(this.getInvoiceTotal());
    }
    
    public int getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(int invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public Date getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(Date invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public List<LineItem> getLineItems() {
        return lineItems;
    }

    public void setLineItems(List<LineItem> lineItems) {
        this.lineItems = lineItems;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    
}
