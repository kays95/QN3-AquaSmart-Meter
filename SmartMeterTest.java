public class SmartMeterTest {

    private static void assertCondition(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertEquals(double expected, double actual, double delta, String message) {
        if (Math.abs(expected - actual) > delta) {
            throw new AssertionError(message + " Expected: " + expected + ", Actual: " + actual);
        }
    }

    public static void main(String[] args) {
        loadingTokenReopensClosedValve();
        excessiveConsumptionClosesValve();
        System.out.println("SmartMeter tests passed.");
    }

    public static void loadingTokenReopensClosedValve() {
        SmartMeter meter = new SmartMeter("MTR-001", 100);
        meter.recordConsumption(3); // costs 150, closes valve and sets balance to 0
        assertCondition(!meter.isValveOpen(), "Valve should be closed after running out of credit");

        double newBalance = meter.loadToken(500);
        assertCondition(meter.isValveOpen(), "Valve should reopen after loading tokens");
        assertEquals(500.0, newBalance, 0.001, "Balance after token loading should be 500");
    }

    public static void excessiveConsumptionClosesValve() {
        SmartMeter meter = new SmartMeter("MTR-002", 200);
        boolean dispensed = meter.recordConsumption(5); // costs 250

        assertCondition(dispensed, "Consumption should be dispensed when credit is sufficient");
        assertEquals(0.0, meter.getCreditBalance(), 0.001, "Credit balance should be zero after over-consumption");
        assertCondition(!meter.isValveOpen(), "Valve should be closed after credit is exhausted");
    }
}
