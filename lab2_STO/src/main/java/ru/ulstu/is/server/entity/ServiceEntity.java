package ru.ulstu.is.server.entity;

public class ServiceEntity extends BaseEntity {
    private String name, description;
    private Integer price, durationMinutes;
    public String getName() {
        return name;
    }
    public void setName(String v) {
        name = v;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String v) {
        description = v;
    }
    public Integer getPrice() {
        return price;
    }
    public void setPrice(Integer v) {
        price = v;
    }
    public Integer getDurationMinutes() {
        return durationMinutes;
    }
    public void setDurationMinutes(Integer v) {
        durationMinutes = v;
    }
}
