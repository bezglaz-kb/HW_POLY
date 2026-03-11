package taxes;

public class TaxSixPercent extends TaxSystem {
    @Override
    public int calcTaxFor(int debit, int credit) {
        int tax = debit * 6 / 100;
        return tax;
    }
}
