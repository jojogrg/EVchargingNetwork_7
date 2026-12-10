package org.example;

public final class Main {
    public static void main(String[] args) {
        NetworkManager network = new NetworkManager();
        ChargingSite site = network.createChargingSite(
                "Handelskai Charging", "Handelskai 100, Vienna");
        System.out.println("US-01: Created " + site.getName() + " at " + site.getAddress());

        ChargePoint ac = network.addChargePoint(site.getName(), ChargePoint.ChargingMode.AC);
        ChargePoint dc = network.addChargePoint(site.getName(), ChargePoint.ChargingMode.DC);
        System.out.println("US-02: Added " + ac.getChargingMode() + " and " + dc.getChargingMode()
                + " points. Total: " + site.getChargePoints().size());

        ChargePoint.OperationalState previousState = ac.getOperationalState();
        network.setChargePointState(site.getName(), 1, ChargePoint.OperationalState.OUT_OF_ORDER);
        System.out.println("US-03: Point 1 changed from " + previousState
                + " to " + ac.getOperationalState());

        UserManager users = new UserManager();
        Customer customer = users.registerCustomer(
                "Mara Demo", "mara@example.test", "DemoPass-21");
        System.out.println("US-21: Registered " + customer.getEmail());
        System.out.println("US-22: Login with correct password: "
                + users.login(customer.getEmail(), "DemoPass-21"));
        System.out.println("US-22: Login with wrong password: "
                + users.login(customer.getEmail(), "Incorrect"));
    }

    public static void ADD (){
        int num = 1;
        int num2 = 2;
        System.out.println("test");
    }
}