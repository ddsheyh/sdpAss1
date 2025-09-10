public class PhoneBuilder {
    public Phone buildPhone() {
        return new BuilderPhone.Builder()
                .setModel("15 Pro")
                .setBrand("Iphone")
                .setPrice(699)
                .setHas5g(true)
                .build();
    }
}
