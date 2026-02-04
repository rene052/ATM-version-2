package com.atm.models;

public class Technician {
    private String uid;
    private String pin;
    private boolean canEditATM;
    private boolean canMakeChanges;

    public Technician(String uid, String pin) {
        this.uid = uid;
        this.pin = pin;
        this.canEditATM = true;
        this.canMakeChanges = true;
    }

    public String getUid() { return uid; }
    public String getPin() { return pin; }
    public boolean canEditATM() { return canEditATM; }
    public boolean canMakeChanges() { return canMakeChanges; }
    public void setEditPermission(boolean permission) { this.canEditATM = permission; }
    public void setChangePermission(boolean permission) { this.canMakeChanges = permission; }
}
