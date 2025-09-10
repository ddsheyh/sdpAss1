class Phone {
    private final String model;
    private final String brand;
    private final int price;
    private boolean has5g;

    private Phone(BuilderPhone.Builder builder) {
        this.model = builder.model;
        this.brand = builder.brand;
        this.price = builder.price;
        this.has5g = builder.has5g;
    }

    public String getModel() {
        return model;
    }
    public String getBrand() {
        return brand;
    }
    public int getPrice() {
        return price;
    }
    public boolean has5g() {
        return has5g;
    }

    @Override
    public String toString() {
        return "Phone [model=" + model + ", brand=" + brand + ", price=" + price + ", has5g=" + has5g + "]";
    }
}
