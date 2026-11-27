package ru.ulstu.is.server.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bookings")
public class BookingEntity extends BaseEntity {

    private String customerName;
    private String phone;
    private String date;
    private String status;

    // Связь с услугой
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "service_id", nullable = false)
    private ServiceEntity service;

    // Связь с автомобилем
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "car_id", nullable = false)
    private CarEntity car;

    // Связь с пользователем
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ServiceEntity getService() {
        return service;
    }

    public void setService(ServiceEntity service) {
        if (this.service == service) {
            return;
        }

        ServiceEntity old = this.service;
        this.service = service;

        if (old != null) {
            old.getBookings().remove(this);
        }

        if (service != null &&
                !service.getBookings().contains(this)) {
            service.getBookings().add(this);
        }
    }

    public CarEntity getCar() {
        return car;
    }

    public void setCar(CarEntity car) {
        if (this.car == car) {
            return;
        }

        CarEntity old = this.car;
        this.car = car;

        if (old != null) {
            old.getBookings().remove(this);
        }

        if (car != null && !car.getBookings().contains(this)) {
            car.getBookings().add(this);
        }
    }

    // Получение пользователя
    public UserEntity getUser() {
        return user;
    }

    // Установка двунаправленной связи
    public void setUser(UserEntity user) {
        if (this.user == user) {
            return;
        }

        UserEntity old = this.user;
        this.user = user;

        if (old != null) {
            old.getBookings().remove(this);
        }

        if (user != null &&
                !user.getBookings().contains(this)) {
            user.getBookings().add(this);
        }
    }
}