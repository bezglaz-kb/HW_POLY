import taxes.TaxFifteenPercent;
import taxes.TaxSixPercent;
import taxes.TaxSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaxSystem nalog6 = new TaxSixPercent();
        TaxSystem nalog15 = new TaxFifteenPercent();

        Company microsoft = new Company("Microsoft", nalog6);
        Company apple = new Company("Apple", nalog15);

        microsoft.shiftMoney(100);
        microsoft.payTaxes();

        apple.shiftMoney(50);
        apple.shiftMoney(50);
        apple.payTaxes();

        apple.shiftMoney(1000);
        apple.shiftMoney(-500);
        apple.shiftMoney(-400);
        apple.payTaxes();

        apple.shiftMoney(-400);
        apple.payTaxes();

        apple.setTaxSystem(new TaxSixPercent());
        apple.shiftMoney(100);
        apple.payTaxes();

    }
}
