import java.util.ArrayList;
import java.util.List;

class Invoice {}
class TaxReturn {}
/*
 Let's say our domain is a single country; if so,
  there shoud only be one TaxAgency object in existence
 */
class TaxAgency {
    private List<Invoice> invoices;
    private List<TaxReturn> taxReturns;

    // 1st: make the constructor private
    private TaxAgency() {
        invoices = new ArrayList<>();
        taxReturns = new ArrayList<>();
    }

    // 2nd: have a *static* attribute for representing the one instance
    //   (if it's been created already)
    //  field, instance variable, attribute  we've used as synonyms
    private static TaxAgency theTaxAgency; // initially null

    // 3rd: have a static method for returning the tax agency,
    //   which creates it if it doesn't exist already
    public static TaxAgency getInstance() {
        if(theTaxAgency == null)
            theTaxAgency = new TaxAgency();
        return theTaxAgency;
    }

}

public class SingletonExample {
    static void main() {
        TaxAgency agency = TaxAgency.getInstance();
    }
}
