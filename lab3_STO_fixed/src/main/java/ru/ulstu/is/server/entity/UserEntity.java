package ru.ulstu.is.server.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "app_users")
public class UserEntity extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role = UserRole.CLIENT;

    // Связь с автомобилями
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<CarEntity> cars = new ArrayList<>();

    // Связь с записями на ремонт
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<BookingEntity> bookings = new ArrayList<>();

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public List<CarEntity> getCars() {
        return cars;
    }

    public List<BookingEntity> getBookings() {
        return bookings;
    }

    public void addCar(CarEntity car) {
        car.setUser(this);
    }

    public void addBooking(BookingEntity booking) {
        booking.setUser(this);
    }
}