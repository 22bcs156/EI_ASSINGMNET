package adapter;
public class PaymentAdapter implements PaymentProcessor {
    private OldPaymentSystem oldSys;
    public PaymentAdapter(OldPaymentSystem o){ oldSys=o; }
    public void pay(String acct,double amt){ oldSys.makePayment(acct,amt); }
}
