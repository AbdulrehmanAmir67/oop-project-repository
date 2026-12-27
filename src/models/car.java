package models;

public class car extends vehicle{
    private String transmission;
    private boolean withAC;
    car(){
        super();
        this.transmission="null";
        this.withAC=false;
    }
    car(String transmission,boolean withAC, String vehicleId, int dailyRate, String vehicleMake, String vehicleModel,String vehicleVariant, String vehicleColor, String numberPlate, boolean isAvailable, boolean outOFCity){
        super(vehicleMake,vehicleModel,vehicleVariant,numberPlate,vehicleColor,vehicleId,dailyRate,isAvailable,outOFCity);
        this.transmission=transmission;
        this.withAC=withAC;
    }
    public String getTransmission() {
        return transmission;
    }
    public void setTransmission(String transmission) {
        this.transmission = transmission;
    }
    public boolean getWithAC() {
        return withAC;
    }
    public void setWithAC(boolean withAC) {
        this.withAC = withAC;
    }

}
