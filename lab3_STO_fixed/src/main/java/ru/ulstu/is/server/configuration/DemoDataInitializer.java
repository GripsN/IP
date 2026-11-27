package ru.ulstu.is.server.configuration;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.ulstu.is.server.dto.*;
import ru.ulstu.is.server.entity.BodyType;
import ru.ulstu.is.server.repository.*;
import ru.ulstu.is.server.service.*;
@Component
public class DemoDataInitializer implements CommandLineRunner {
    private final CarService cars;
    private final ServiceService services;
    private final BookingService bookings;
    private final CarRepository carRepository;
    private final ServiceRepository serviceRepository;
    private final BookingRepository bookingRepository;
    public DemoDataInitializer(CarService cars, ServiceService services, BookingService bookings,
            CarRepository carRepository, ServiceRepository serviceRepository, BookingRepository bookingRepository) {
        this.cars = cars; this.services = services; this.bookings = bookings;
        this.carRepository = carRepository; this.serviceRepository = serviceRepository;
        this.bookingRepository = bookingRepository;
    }
    @Override
    @Transactional
    public void run(String... args) {
        if (carRepository.count() == 0) {
            cars.create(new CarRq("Toyota", "Camry", "А123ВС73", 2018, BodyType.SEDAN));
            cars.create(new CarRq("Kia", "Rio", "В456ОР73", 2020, BodyType.SEDAN));
            cars.create(new CarRq("Hyundai", "Solaris", "Е789КТ73", 2019, BodyType.SEDAN));
        }
        if (serviceRepository.count() == 0) {
            services.create(new ServiceRq("Диагностика автомобиля", "Компьютерная диагностика систем", 1500, 40));
            services.create(new ServiceRq("Замена масла", "Замена моторного масла и фильтра", 1200, 30));
            services.create(new ServiceRq("Шиномонтаж", "Снятие и установка комплекта колёс", 2200, 60));
            services.create(new ServiceRq("Ремонт тормозов", "Проверка и обслуживание тормозной системы", 3000, 90));
        }
        if (bookingRepository.count() == 0) {
            Long car1 = carRepository.findAll().get(0).getId();
            Long car2 = carRepository.findAll().get(1).getId();
            Long car3 = carRepository.findAll().get(2).getId();
            Long srv1 = serviceRepository.findAll().get(0).getId();
            Long srv2 = serviceRepository.findAll().get(1).getId();
            Long srv3 = serviceRepository.findAll().get(2).getId();
            bookings.create(new BookingRq("Иван Иванов", "+79991234567", car1, srv1, "2026-11-05T10:00", "Новая"));
            bookings.create(new BookingRq("Пётр Петров", "+79997654321", car2, srv2, "2026-11-06T12:30", "Подтверждена"));
            bookings.create(new BookingRq("Алексей Сидоров", "+79995554433", car3, srv3, "2026-11-07T15:00", "В работе"));
        }
    }
}
