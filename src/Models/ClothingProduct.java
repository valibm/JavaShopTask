package Models;

public class ClothingProduct extends Product {
    private String size;
    private String material;

    public ClothingProduct(String productCode, String productName, double price, String size, String material) {
        super(productCode, productName, price);
        this.size = size;
        this.material = material;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }
}
