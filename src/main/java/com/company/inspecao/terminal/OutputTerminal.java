package com.company.inspecao.terminal;

public class OutputTerminal {
    private String inspectionId;
    private String account;

    public OutputTerminal(String inspectionId, String account) {
        this.inspectionId = inspectionId;
        this.account = account;
    }

    public String getInspectionId() {
        return inspectionId;
    }

    public void setInspectionId(String inspectionId) {
        this.inspectionId = inspectionId;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }
}
