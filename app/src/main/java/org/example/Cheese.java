package org.example;

public class Cheese {
    private final String milkTreatment;
    private final boolean organic;
    private final Double moisture;
    private final String milkType;

    public Cheese(String milkTreatment, boolean organic, Double moisture, String milkType) {
        this.milkTreatment = milkTreatment;
        this.organic = organic;
        this.moisture = moisture;
        this.milkType = milkType;
    }

    public String getMilkTreatment() {
        return milkTreatment;
    }

    public boolean isOrganic() {
        return organic;
    }

    public Double getMoisture() {
        return moisture;
    }
    public String getMilkType() {
        return milkType;
    }
}