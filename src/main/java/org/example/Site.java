package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** A site (location) of the charging network with its charging points. */
public class Site {
    private final String siteId;
    private String name;
    private String address;
    private final List<ChargingPoint> chargingPoints;

    public Site(String siteId) {
        this.siteId = siteId;
        this.chargingPoints = new ArrayList<>();
    }

    public String getSiteId() {
        return siteId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public Site setName(String name) {
        this.name = name;
        return this;
    }

    public Site setAddress(String address) {
        this.address = address;
        return this;
    }

    public void addChargingPoint(ChargingPoint chargingPoint) {
        chargingPoints.add(chargingPoint);
    }

    public Site removeChargingPoint(String chargingPointId) {
        chargingPoints.removeIf(cp -> cp.getChargingPointId().equals(chargingPointId));
        return this;
    }

    public List<ChargingPoint> getChargingPoints() {
        return Collections.unmodifiableList(chargingPoints);
    }

    @Override
    public String toString() {
        int n = chargingPoints.size();
        return siteId + ": " + name + " (" + address + ") - " + n + (n == 1 ? " charging point" : " charging points");
    }
}