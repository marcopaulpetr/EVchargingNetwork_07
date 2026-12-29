package org.example;

import java.util.ArrayList;
import java.util.List;

/** Manages all charging points of the network. */
public class ChargingPointManager {
    private static final ChargingPointManager INSTANCE = new ChargingPointManager();

    private final List<ChargingPoint> chargingPoints;

    private ChargingPointManager() {
        this.chargingPoints = new ArrayList<>();
    }

    public static ChargingPointManager getInstance() {
        return INSTANCE;
    }

    /** Creates the charging point and adds it to the given site. */
    public ChargingPoint createChargingPoint(ChargingPoint chargingPoint) {
        chargingPoints.add(chargingPoint);
        return chargingPoint;
    }

    public ChargingPoint readChargingPoint(String chargingPointId) {
        return chargingPoints.stream()
                .filter(cp -> cp.getChargingPointId().equals(chargingPointId))
                .findFirst().orElse(null);
    }

    public List<ChargingPoint> readChargingPoints(String siteId) {
        return chargingPoints.stream()
                .filter(cp -> cp.getSite().getSiteId().equals(siteId))
                .toList();
    }

    /** Copies mode and status of the given charging point into the existing one with the same id. */
    public ChargingPoint updateChargingPoint(ChargingPoint chargingPoint) {
        ChargingPoint existing = readChargingPoint(chargingPoint.getChargingPointId());
        existing.setChargingPointMode(chargingPoint.getChargingPointMode())
                .setChargingPointStatus(chargingPoint.getChargingPointStatus());
        return existing;
    }

    /** Deletes the charging point from the manager and from its site. */
    public void deleteChargingPoint(String chargingPointId) {
        ChargingPoint existing = readChargingPoint(chargingPointId);
        chargingPoints.remove(existing);
    }

    public List<ChargingPoint> readAll() {
        return List.copyOf(chargingPoints);
    }

    /** Empties this manager (used before every scenario). */
    public ChargingPointManager clear() {
        chargingPoints.clear();
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Charging Points:");
        for (ChargingPoint cp : chargingPoints) sb.append("\n  ").append(cp);
        return sb.toString();
    }
}