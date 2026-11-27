package ru.ulstu.is.server.entity;

public class BookingEntity extends BaseEntity {
    private String customerName, phone, date, status;
    private ServiceEntity service;
    private CarEntity car;
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String v) {
        customerName = v;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String v) {
        phone = v;
    }
    public String getDate() {
        return date;
    }
    public void setDate(String v) {
        date = v;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String v) {
        status = v;
    }
    public ServiceEntity getService() {
        return service;
    }
    public void setService(ServiceEntity v) {
        service = v;
    }
    public CarEntity getCar() {
        return car;
    }
    public void setCar(CarEntity v) {
        car = v;
    }
}
