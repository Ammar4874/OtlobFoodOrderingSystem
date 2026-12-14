
package payments;

import interfaces.Payment;

public class CashPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " EGP using Cash.");
    }
}
