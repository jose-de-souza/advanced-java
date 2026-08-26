public final class ApiEvolutionExample {
    interface PricingPolicy {
        int price(int base);
        default String version() { return "v2-compatible-default"; }
    }

    static final class ExistingPolicy implements PricingPolicy {
        @Override public int price(int base) { return base; }
    }

    public static void main(String[] args) {
        PricingPolicy policy = new ExistingPolicy();
        System.out.println("price=" + policy.price(100));
        System.out.println("api=" + policy.version());
    }
}
