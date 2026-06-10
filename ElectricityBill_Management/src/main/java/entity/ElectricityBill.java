package entity;

public class ElectricityBill {

    private int billid;
    private String consumerName;
    private String meterNumber;
    private String connectionType;
    private String billDate;
    private int unitsConsumed;
    private double amount;
    private boolean paid;

    public ElectricityBill() {
    }

    public ElectricityBill(String consumerName,
                           String meterNumber,
                           String connectionType,
                           String billDate,
                           int unitsConsumed,
                           double amount,
                           boolean paid) {

        this.consumerName = consumerName;
        this.meterNumber = meterNumber;
        this.connectionType = connectionType;
        this.billDate = billDate;
        this.unitsConsumed = unitsConsumed;
        this.amount = amount;
        this.paid = paid;
    }

    public int getBillid() {
        return billid;
    }

    public void setBillid(int billid) {
        this.billid = billid;
    }

    public String getConsumerName() {
        return consumerName;
    }

    public void setConsumerName(String consumerName) {
        this.consumerName = consumerName;
    }

    public String getMeterNumber() {
        return meterNumber;
    }

    public void setMeterNumber(String meterNumber) {
        this.meterNumber = meterNumber;
    }

    public String getConnectionType() {
        return connectionType;
    }

    public void setConnectionType(String connectionType) {
        this.connectionType = connectionType;
    }

    public String getBillDate() {
        return billDate;
    }

    public void setBillDate(String billDate) {
        this.billDate = billDate;
    }

    public int getUnitsConsumed() {
        return unitsConsumed;
    }

    public void setUnitsConsumed(int unitsConsumed) {
        this.unitsConsumed = unitsConsumed;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public boolean getPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }
    
}