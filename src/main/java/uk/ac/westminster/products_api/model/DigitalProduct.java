package uk.ac.westminster.products_api.model;

import uk.ac.westminster.products_api.Discountable;

public class DigitalProduct extends Product implements Discountable {
    private String downloadUrl;

    private double fileSizeMB;

    private double discountedPrice;

    public DigitalProduct(){

    }
    public DigitalProduct(Long id,String name,double price,String downloadUrl,double fileSizeMB){
        super(id,name,price);
        this.downloadUrl = downloadUrl;
        this.fileSizeMB = fileSizeMB;
        this.discountedPrice = price;

    }
    public String getDownloadUrl() {
        return downloadUrl;

    }
    public double getFileSizeMB() {
        return fileSizeMB;
    }
    @Override
    public String getSummary(){
        return "Digital : Name"+getName()+"|Price"+getPrice()+"|Url"+downloadUrl+"|File Size"+fileSizeMB;
    }

    @Override
    public void applyDiscount(double rate) {
        if (rate < 0 || rate > 0.20) {
            throw new IllegalArgumentException(
                    "Discount must be between 0 and 20%"
            );
        }

        discountedPrice = getPrice() * (1 - rate);
    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }
}
