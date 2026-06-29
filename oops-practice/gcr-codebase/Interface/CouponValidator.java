// ─── Interface ───────────────────────────────────────────────────────────────
interface CouponValidator {

    // Abstract method: implemented by ShoppingCart
    boolean validateCoupon(String code);

    // Static method: coupon must be 6–12 characters long
    static boolean isLengthValid(String code) {
        return code != null && code.length() >= 6 && code.length() <= 12;
    }
}

// ─── Implementation ───────────────────────────────────────────────────────────
class ShoppingCart implements CouponValidator {

    // A set of active/accepted coupon codes
    private static final String[] VALID_COUPONS = {
        "SAVE20", "DISCOUNT50", "WELCOME10", "FLASH99"
    };

    @Override
    public boolean validateCoupon(String code) {
        // Rule 1: length must be valid
        if (!CouponValidator.isLengthValid(code)) return false;

        // Rule 2: code must exist in the store's coupon list
        for (String valid : VALID_COUPONS) {
            if (valid.equalsIgnoreCase(code)) return true;
        }
        return false;
    }
}

// ─── Main ─────────────────────────────────────────────────────────────────────
class Main {

    public static void main(String[] args) {

        String[] couponsToCheck = {
            "SAVE20",       // valid
            "DISCOUNT50",   // valid
            "HELLO",        // too short (5 chars)
             "WELCOME10",   // valid
            "EXPIRED123456789", // too long (17 chars)
            "FLASH99",      // valid
            "UNKNOWN1"      // right length, but not in store
        };

        ShoppingCart cart = new ShoppingCart();

        System.out.println("╔══════════════════════╦══════════╗");
        System.out.println("║ Coupon Code          ║ Status   ║");
        System.out.println("╠══════════════════════╬══════════╣");

        for (String code : couponsToCheck) {
            String status = cart.validateCoupon(code) ? "✔ Valid" : "✘ Invalid";
            System.out.printf("║ %-20s ║ %-8s ║%n", code, status);
        }

        System.out.println("╚══════════════════════╩══════════╝");
    }
}