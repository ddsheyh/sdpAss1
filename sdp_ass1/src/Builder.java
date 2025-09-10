public class BuilderPhone {
    private String model;
    private String brand;
    private int price;
    private boolean has5g = false;

    private BuilderPhone(Builder builder) {
        this.model = builder.model;
        this.brand = builder.brand;
        this.price = builder.price;
        this.has5g = builder.has5g;
    }

    public static class Builder {
        private String model;
        private String brand;
        private int price;
        private boolean has5g;

        public Builder setModel(String model) {
            this.model = model;
            return this;
        }
        public Builder setBrand(String brand) {
            this.brand = brand;
            return this;
        }
        public Builder setPrice(int price) {
            this.price = price;
            return this;
        }
        public Builder setHas5g(boolean has5g) {
            this.has5g = has5g;
            return this;
        }

        public Phone build() {
            return new Phone(this);
        }
    }
}
