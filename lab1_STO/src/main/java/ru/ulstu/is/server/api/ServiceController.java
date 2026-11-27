package ru.ulstu.is.server.api;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
@RestController
@RequestMapping("/api/1.0/services")
public class ServiceController {
 private final Map<Long, ServiceDto> data = new ConcurrentHashMap<>();
 private final AtomicLong seq = new AtomicLong();
 public ServiceController() {
  create(new ServiceDto(null,"Диагностика автомобиля","Компьютерная диагностика систем",1500,40));
  create(new ServiceDto(null,"Замена масла","Замена моторного масла и фильтра",1200,30));
  create(new ServiceDto(null,"Шиномонтаж","Снятие и установка комплекта колёс",2200,60));
  create(new ServiceDto(null,"Ремонт тормозов","Проверка и обслуживание тормозной системы",3000,90));
 }
 @GetMapping public List<ServiceDto> all(){ return data.values().stream().sorted(Comparator.comparing(ServiceDto::getId)).toList(); }
 @GetMapping("/{id}") public ServiceDto one(@PathVariable Long id){ ServiceDto x=data.get(id); if(x==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Услуга не найдена"); return x; }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public ServiceDto create(@RequestBody ServiceDto dto){ validate(dto); dto.setId(seq.incrementAndGet()); data.put(dto.getId(),dto); return dto; }
 @PutMapping("/{id}") public ServiceDto update(@PathVariable Long id,@RequestBody ServiceDto dto){ one(id); validate(dto); dto.setId(id); data.put(id,dto); return dto; }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){ one(id); data.remove(id); }
 private void validate(ServiceDto d){ if(d.getName()==null||d.getName().isBlank()||d.getPrice()==null||d.getPrice()<0||d.getDurationMinutes()==null||d.getDurationMinutes()<1) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Проверьте название, цену и длительность"); }
}
