package ru.ulstu.is.server.api;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
@RestController
@RequestMapping("/api/1.0/bookings")
public class BookingController {
 private final Map<Long,BookingDto> data=new ConcurrentHashMap<>();
 private final AtomicLong seq=new AtomicLong();
 private final ServiceController services;
 private final CarController cars;
 public BookingController(ServiceController services,CarController cars){this.services=services;this.cars=cars;
  create(new BookingDto(null,"Иван Иванов","+79991234567",1L,1L,"2026-11-10T10:00","Новая"));
  create(new BookingDto(null,"Пётр Петров","+79997654321",2L,2L,"2026-11-11T12:30","Подтверждена"));
  create(new BookingDto(null,"Алексей Сидоров","+79995554433",3L,3L,"2026-11-12T15:00","В работе"));
 }
 @GetMapping public List<BookingDto> all(){return data.values().stream().sorted(Comparator.comparing(BookingDto::getId)).toList();}
 @GetMapping("/{id}") public BookingDto one(@PathVariable Long id){BookingDto x=data.get(id);if(x==null)throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Запись не найдена");return x;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public BookingDto create(@RequestBody BookingDto dto){validate(dto);dto.setId(seq.incrementAndGet());if(dto.getStatus()==null||dto.getStatus().isBlank())dto.setStatus("Новая");data.put(dto.getId(),dto);return dto;}
 @PutMapping("/{id}") public BookingDto update(@PathVariable Long id,@RequestBody BookingDto dto){one(id);validate(dto);dto.setId(id);data.put(id,dto);return dto;}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){one(id);data.remove(id);}
 private void validate(BookingDto d){if(d.getCustomerName()==null||d.getCustomerName().isBlank()||d.getPhone()==null||d.getPhone().isBlank()||d.getDate()==null||d.getDate().isBlank()||d.getServiceId()==null||d.getCarId()==null)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Заполните обязательные поля");services.one(d.getServiceId());cars.one(d.getCarId());}
}
