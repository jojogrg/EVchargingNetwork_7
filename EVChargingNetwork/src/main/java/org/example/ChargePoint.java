package org.example;

import java.util.Objects;

public final class ChargePoint {
    public enum ChargingMode {
        AC, DC
    }

    public enum OperationalState {
        AVAILABLE, OCCUPIED, OUT_OF_ORDER
    }

    private final ChargingMode chargingMode;
    private OperationalState operationalState = OperationalState.AVAILABLE;

    public ChargePoint(ChargingMode chargingMode) {
        this.chargingMode = Objects.requireNonNull(chargingMode);
    }

    public ChargingMode getChargingMode() {
        return chargingMode;
    }

    public OperationalState getOperationalState() {
        return operationalState;
    }

    void setOperationalState(OperationalState state) {
        operationalState = Objects.requireNonNull(state);
    }
}