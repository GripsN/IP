package ru.ulstu.is.server.dto;

import ru.ulstu.is.server.entity.BookingEntity;

public record BookingRs(Long id, String customerName, String phone, Long carId, Long serviceId, String date, String status) {
    public static BookingRs from(BookingEntity e) {
        return new BookingRs(e.getId(), e.getCustomerName(), e.getPhone(), e.getCar().getId(), e.getService().getId(), e.getDate(), e.getStatus());
    }
}
