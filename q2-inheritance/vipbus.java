
public class vipbus extends intercitybus {

    private boolean hasWifi;

    public void VipBus(String registrationNumber, int capacity, double baseFare,
                  String company, boolean hasWifi) {
     super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}