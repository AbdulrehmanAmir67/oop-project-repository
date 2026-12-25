package models;
abstract class vehicle {
    private String vehicleMake;
    private String vehicleModel;
    private String vehicleVariant;
    private String numberPlate;
    private String vehicleColor;
    vehicle(){
        this.vehicleModel = "null";
        this.vehicleMake = "null";
        this.vehicleVariant = "null";
        this.numberPlate = "null";
        this.vehicleColor = "null";
    }
    public vehicle(String vehicleMake,String  vehicleModel,String vehicleVariant,String numberPlate,String vehicleColor) {
        this.vehicleModel = vehicleModel;
        this.vehicleMake = vehicleMake;
        this.vehicleVariant = vehicleVariant;
        this.numberPlate = numberPlate;
        this.vehicleColor = vehicleColor;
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
}
