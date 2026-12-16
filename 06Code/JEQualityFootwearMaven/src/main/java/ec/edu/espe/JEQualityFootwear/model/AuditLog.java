package ec.edu.espe.JEQualityFootwear.model;

import java.text.SimpleDateFormat;
import java.util.Date;

public class AuditLog {
    private String logId;
    private String actionType;
    private String module;
    private String performedBy;
    private String details;
    private String timestamp;

    public AuditLog(String logId, String actionType, String module, String performedBy, String details, String timestamp) {
        this.logId = logId;
        this.actionType = (actionType == null || actionType.isBlank()) ? "EVENTO" : actionType.trim();
        this.module = (module == null || module.isBlank()) ? "Sistema" : module.trim();
        this.performedBy = (performedBy == null || performedBy.isBlank()) ? "Sistema" : performedBy.trim();
        this.details = (details == null || details.isBlank()) ? "Operacion ejecutada" : details.trim();
        this.timestamp = (timestamp == null || timestamp.isBlank())
                ? new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date())
                : timestamp;
    }

    public String getLogId() { return logId; }
    public String getActionType() { return actionType; }
    public String getModule() { return module; }
    public String getPerformedBy() { return performedBy; }
    public String getDetails() { return details; }
    public String getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return "[" + timestamp + "] (" + actionType + ") " + module + " - " + performedBy + ": " + details;
    }
}