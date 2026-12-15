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
    public ChargingPoint createChargingPoint(ChargingPoint chargingPoint, Site site) {
        chargingPoints.add(chargingPoint);
        site.addChargingPoint(chargingPoint);
        return chargingPoint;
    }

    public ChargingPoint readChargingPoint(String chargingPointId) {
        return chargingPoints.stream()
                .filter(cp -> cp.getChargingPointId().equals(chargingPointId))
                .findFirst().orElse(null);
    }

    /** Copies mode and status of the given charging point into the existing one with the same id. */
    public boolean updateChargingPoint(ChargingPoint chargingPoint) {
        ChargingPoint existing = (chargingPoint == null) ? null : readChargingPoint(chargingPoint.getChargingPointId());
        if (existing == null) return false;
        existing.setChargingPointMode(chargingPoint.getChargingPointMode())
                .setChargingPointStatus(chargingPoint.getChargingPointStatus());
        return true;
    }

    /** Deletes the charging point from the manager and from its site. */
    public boolean deleteChargingPoint(String chargingPointId) {
        ChargingPoint existing = readChargingPoint(chargingPointId);
        if (existing == null) return false;
        chargingPoints.remove(existing);
        for (Site site : SiteManager.getInstance().readAll())
            site.removeChargingPoint(chargingPointId);
        return true;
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