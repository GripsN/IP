package ru.ulstu.is.server.entity;

public class CarEntity extends BaseEntity {
    private String brand, model, plateNumber;
    private Integer year;
    private BodyType bodyType;
    public BodyType getBodyType() {
        return bodyType;
    }

    public void setBodyType(BodyType bodyType) {
        this.bodyType = bodyType;
    }

    public String getBrand() {
        return brand;
    }
    public void setBrand(String v) {
        brand = v;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String v) {
        model = v;
    }
    public String getPlateNumber() {
        return plateNumber;
    }
    public void setPlateNumber(String v) {
        plateNumber = v;
    }
    public Integer getYear() {
        return year;
    }
    public void setYear(Integer v) {
        year = v;
    }
}
