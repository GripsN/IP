package ru.ulstu.is.server.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "services")
public class ServiceEntity extends BaseEntity {
    @OneToMany(mappedBy = "service", fetch = FetchType.LAZY)
    private java.util.List<BookingEntity> bookings = new java.util.ArrayList<>();

    public java.util.List<BookingEntity> getBookings() { return bookings; }
    public void addBooking(BookingEntity booking) {
        if (!bookings.contains(booking)) bookings.add(booking);
        if (booking.getService() != this) booking.setService(this);
    }
    public void removeBooking(BookingEntity booking) {
        bookings.remove(booking);
        if (booking.getService() == this) booking.setService(null);
    }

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
