import java.util.*;

public interface InvoiceStore {
    void save(String invoiceId, java.util.List<String> lines);
}
