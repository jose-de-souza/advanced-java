public final class ModernModelingExample {
    sealed interface PaymentResult permits Approved, Declined {}
    record Approved(String authorization) implements PaymentResult {}
    record Declined(String reason) implements PaymentResult {}

    static String message(PaymentResult result) {
        return switch (result) {
            case Approved(var authorization) -> "approved:" + authorization;
            case Declined(var reason) -> "declined:" + reason;
        };
    }

    public static void main(String[] args) {
        System.out.println(message(new Approved("AUTH-7")));
        System.out.println(message(new Declined("limit")));
    }
}
