public abstract class Exporter {

    // Base contract:
    // - request must be non-null
    // - title/body may be null
    // - exporters may throw IllegalArgumentException if format limits reached
    public final ExportResult export(ExportRequest req) {
        if (req == null) {
            throw new IllegalArgumentException("request cannot be null");
        }
        return doExport(req);
    }

    protected abstract ExportResult doExport(ExportRequest req);
}
