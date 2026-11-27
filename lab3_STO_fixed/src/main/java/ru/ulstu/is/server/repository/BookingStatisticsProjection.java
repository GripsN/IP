package ru.ulstu.is.server.repository;
public interface BookingStatisticsProjection {
    String getServiceName();
    Long getBookingCount();
    Long getTotalRevenue();
}
