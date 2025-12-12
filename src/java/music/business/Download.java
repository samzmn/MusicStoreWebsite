package music.business;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author hassanzmn
 */
public class Download implements Serializable{
    
    private User user;

    private Date downloadDate;

    private String productCode;

    
    public Download() {
    }
    
    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public Date getDownloadDate() {
        return downloadDate;
    }

    public void setDownloadDate(Date downloadDate) {
        this.downloadDate = downloadDate;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

}
