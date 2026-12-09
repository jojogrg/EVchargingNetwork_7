package org.example;

import java.util.ArrayList;
import java.util.List;

public final class ChargingSite {
    private final String name;
    private final String address;
    private final List<ChargePoint> chargePoints = new ArrayList<>();

    public ChargingSite(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    void addChargePoint(ChargePoint point) {
        chargePoints.add(point);
    }

    public List<ChargePoint> getChargePoints() {
        return List.copyOf(chargePoints);
    }
}