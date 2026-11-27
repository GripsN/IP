package ru.ulstu.is.server.api;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
@RestController
@RequestMapping("/api/1.0/cars")
public class CarController {
 private final Map<Long,CarDto> data=new ConcurrentHashMap<>();
 private final AtomicLong seq=new AtomicLong();
 public CarController(){
  create(new CarDto(null,"Toyota","Camry","А123ВС73",2018));
  create(new CarDto(null,"Kia","Rio","В456ОР73",2020));
  create(new CarDto(null,"Hyundai","Solaris","Е789КТ73",2019));
 }
 @GetMapping public List<CarDto> all(){return data.values().stream().sorted(Comparator.comparing(CarDto::getId)).toList();}
 @GetMapping("/{id}") public CarDto one(@PathVariable Long id){CarDto x=data.get(id);if(x==null)throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Автомобиль не найден");return x;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public CarDto create(@RequestBody CarDto dto){validate(dto);dto.setId(seq.incrementAndGet());data.put(dto.getId(),dto);return dto;}
 @PutMapping("/{id}") public CarDto update(@PathVariable Long id,@RequestBody CarDto dto){one(id);validate(dto);dto.setId(id);data.put(id,dto);return dto;}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){one(id);data.remove(id);}
 private void validate(CarDto d){if(d.getBrand()==null||d.getBrand().isBlank()||d.getModel()==null||d.getModel().isBlank()||d.getPlateNumber()==null||d.getPlateNumber().isBlank()||d.getYear()==null||d.getYear()<1900||d.getYear()>2100)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Заполните марку, модель, госномер и год автомобиля");}
}
