package music.business;

import java.io.Serializable;
import java.text.NumberFormat;

/**
 *
 * @author hassanzmn
 */
public class Product implements Serializable{
    
    private Long Id;

    private String code;

    private String description;

    private double price;

    public Product() {
    }
    
    public String getArtistName(){
        return description.substring(0, description.indexOf(" - "));
    }
    
    public String getAlbumName(){
        return description.substring(description.indexOf(" - ") + 3);
    }
    
    public String getPriceCurrencyFormat(){
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        return currency.format(price);
    }
    
    public String getImageURL(){
        return "/images/" + code + "_cover.jpg";
    }
    
    public String getProductType(){
        return "Audio CD";
    }    
    
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long productId) {
        this.Id = productId;
    }

}
