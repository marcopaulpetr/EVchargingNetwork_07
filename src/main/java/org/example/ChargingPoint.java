package org.example;

/** A single charging point (EVSE) of a site. */
public class ChargingPoint {
    private final String chargingPointId;
    private ChargingPointMode chargingMode;
    private ChargingPointStatus status;
    private Site site;

    /** Creates an available charging point; the charging mode is set afterwards with setChargingPointMode. */
    public ChargingPoint(String chargingPointId) {
        this.chargingPointId = chargingPointId;
        this.status = ChargingPointStatus.AVAILABLE;
    }

    public String getChargingPointId() {
        return chargingPointId;
    }

    public ChargingPointMode getChargingPointMode() {
        return chargingMode;
    }

    public ChargingPointStatus getChargingPointStatus() {
        return status;
    }

    public Site getSite() { return site; }

    public ChargingPoint setChargingPointMode(ChargingPointMode chargingMode) {
        this.chargingMode = chargingMode;
        return this;
    }

    public ChargingPoint setChargingPointStatus(ChargingPointStatus status) {
        this.status = status;
        return this;
    }
    public ChargingPoint setSite(Site site) {
        this.site = site;
        return this;
    }

    @Override
    public String toString() {
        return chargingPointId + ": " + chargingMode + ", " + status;
    }
}