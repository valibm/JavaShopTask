package Models;

public class Laptop extends Product {
    private byte warranty;

    public Laptop(String productCode, String productName, double price, byte warranty) {
        super(productCode, productName, price);
        this.warranty = warranty;
    }

    public byte getWarranty() {
        return warranty;
    }

    public void setWarranty(byte warranty) {
        this.warranty = warranty;
    }
}
