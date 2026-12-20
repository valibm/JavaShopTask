package Models;

public class ElectronicProduct extends Product {
    private byte warranty;

    public ElectronicProduct(String productCode, String productName, double price, byte warranty) {
        super(productCode, productName, price);
        this.warranty = warranty;
    }

    public byte getWarranty() {
        return warranty;
    }

    public void setWarranty(byte warranty) {
        this.warranty = warranty;
    }

    @Override
    public String toString() {
        return "ElectronicProduct{" +
                "warranty=" + warranty +
                "} " + super.toString();
    }
}
