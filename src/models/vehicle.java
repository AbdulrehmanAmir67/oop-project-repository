package models;
abstract class vehicle {
    private String vehicleId;
    private int dailyRate;
    private String vehicleMake;
    private String vehicleModel;
    private String vehicleVariant;
    private String numberPlate;
    private String vehicleColor;
    private boolean isAvailable;
    private boolean outOFCity;
    vehicle(){
        this.vehicleModel = "null";
        this.vehicleMake = "null";
        this.vehicleVariant = "null";
        this.numberPlate = "null";
        this.vehicleColor = "null";
        this.vehicleId= "null";
        this.dailyRate= 0;
        this.isAvailable= false;
        this.outOFCity= false;
    }
    public vehicle(String vehicleMake,String vehicleModel,String vehicleVariant,String numberPlate,String vehicleColor, String vehicleId, int dailyRate, boolean isAvailable, boolean outOFCity) {
        this.vehicleModel = vehicleModel;
        this.vehicleMake = vehicleMake;
        this.vehicleVariant = vehicleVariant;
        this.numberPlate = numberPlate;
        this.vehicleColor = vehicleColor;
        this.vehicleId = vehicleId;
        this.dailyRate = dailyRate;
        this.isAvailable = isAvailable;
        this.outOFCity = outOFCity;
    }
    public String getVehicleMake() {

        return vehicleMake;
    }
    public void setVehicleMake(String vehicleMake) {

        this.vehicleMake = vehicleMake;
    }
    public String getVehicleModel() {

        return vehicleModel;
    }
    public void setVehicleModel(String vehicleModel) {

        this.vehicleModel = vehicleModel;
    }
    public String getVehicleVariant() {

        return vehicleVariant;
    }
    public void setVehicleVariant(String vehicleVariant) {

        this.vehicleVariant = vehicleVariant;
    }
    public String getNumberPlate() {

        return numberPlate;
    }
    public void setNumberPlate(String numberPlate) {

        this.numberPlate = numberPlate;
    }
    public String getVehicleColor() {

        return vehicleColor;
    }
    public void setVehicleColor(String vehicleColor) {
        vehicleColor = vehicleColor;
    }
    public String getVehicleId() {
        return vehicleId;
    }
    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }
    public boolean getIsAvailable(){
        return isAvailable;
    }
    public void setIsAvailable(boolean isAvailable){
        this.isAvailable=isAvailable;
    }
    public boolean getoutofcity(){
        return outOFCity;
    }
    public void setOutOFCity(boolean outOFCity){
        this.outOFCity= outOFCity;
    }
    public int getDailyRate(){
        return dailyRate;
    }
    public void setDailyRate(int dailyRate){
        this.dailyRate= dailyRate;
    }
}
