package pe.com.demos.simplecleancrud.controller.dto;

public class CardWebDto {
    private String transmissionType;
    private String color;
    private String manufacturedBy;

    public String getTransmissionType() {
        return transmissionType;
    }

    public void setTransmissionType(String transmissionType) {
        this.transmissionType = transmissionType;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getManufacturedBy() {
        return manufacturedBy;
    }

    public void setManufacturedBy(String manufacturedBy) {
        this.manufacturedBy = manufacturedBy;
    }

    @Override
    public String toString() {
        return "CardWebDto{" +
                "transmissionType='" + transmissionType + '\'' +
                ", color='" + color + '\'' +
                ", manufacturedBy='" + manufacturedBy + '\'' +
                '}';
    }
}
