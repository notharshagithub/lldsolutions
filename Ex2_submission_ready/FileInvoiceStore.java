import java.util.*;

public class FileInvoiceStore implements InvoiceStore {

    private final FileStore store;

    public FileInvoiceStore(FileStore store) {
        this.store = store;
    }

    public void save(String invoiceId, List<String> lines) {
        store.write(invoiceId, lines);
    }
}
