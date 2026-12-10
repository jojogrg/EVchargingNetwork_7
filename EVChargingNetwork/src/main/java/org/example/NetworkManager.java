package org.example;

import java.util.ArrayList;
import java.util.List;
//PUSH MESSAGE
public final class NetworkManager {
    private final List<ChargingSite> chargingSites = new ArrayList<>();

    public ChargingSite createChargingSite(String name, String address) {
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Address is required");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (chargingSites.stream().anyMatch(site -> site.getName().equals(name))) {
            throw new IllegalArgumentException("Charging site already exists");
        }

        ChargingSite site = new ChargingSite(name, address);
        chargingSites.add(site);
        return site;
    }

    public List<ChargingSite> getChargingSites() {
        return List.copyOf(chargingSites);
    }

    public ChargingSite findChargingSite(String siteName) {
        return chargingSites.stream()
                .filter(site -> site.getName().equals(siteName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Charging site does not exist"));
    }

    public ChargePoint addChargePoint(
            String siteName, ChargePoint.ChargingMode mode) {
        ChargingSite site = findChargingSite(siteName);
        ChargePoint point = new ChargePoint(mode);
        site.addChargePoint(point);
        return point;
    }

    public ChargePoint findChargePoint(String siteName, int pointNumber) {
        List<ChargePoint> points = findChargingSite(siteName).getChargePoints();
        if (pointNumber < 1 || pointNumber > points.size()) {
            throw new IllegalArgumentException("Charge point does not exist");
        }

        return points.get(pointNumber - 1);
    }

    public void setChargePointState(
            String siteName, int pointNumber, ChargePoint.OperationalState newState) {
        findChargePoint(siteName, pointNumber).setOperationalState(newState);
    }
}