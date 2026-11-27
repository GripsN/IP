package ru.ulstu.is.server.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cars")
public class CarEntity extends BaseEntity {

    private String brand;
    private String model;
    private String plateNumber;

    @Column(name = "manufacture_year")
    private Integer year;

    @Enumerated(EnumType.STRING)
    @Column(name = "body_type", length = 30)
    private BodyType bodyType;

    // Связь с записями на ремонт
    @OneToMany(mappedBy = "car", fetch = FetchType.LAZY)
    private List<BookingEntity> bookings = new ArrayList<>();

    // Связь с пользователем
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public BodyType getBodyType() {
        return bodyType;
    }

    public void setBodyType(BodyType bodyType) {
        this.bodyType = bodyType;
    }

    public List<BookingEntity> getBookings() {
        return bookings;
    }

    public void addBooking(BookingEntity booking) {
        if (!bookings.contains(booking)) {
            bookings.add(booking);
        }

        if (booking.getCar() != this) {
            booking.setCar(this);
        }
    }

    public void removeBooking(BookingEntity booking) {
        bookings.remove(booking);

        if (booking.getCar() == this) {
            booking.setCar(null);
        }
    }


    public UserEntity getUser() {
        return user;
    }


    public void setUser(UserEntity user) {
        if (this.user == user) {
            return;
        }

        UserEntity old = this.user;
        this.user = user;

        if (old != null) {
            old.getCars().remove(this);
        }

        if (user != null && !user.getCars().contains(this)) {
            user.getCars().add(this);
        }
    }
}