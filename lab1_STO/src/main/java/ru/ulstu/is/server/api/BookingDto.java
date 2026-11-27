package ru.ulstu.is.server.api;
public class BookingDto {
 private Long id; private String customerName; private String phone; private Long carId; private Long serviceId; private String date; private String status;
 public BookingDto(){}
 public BookingDto(Long id,String customerName,String phone,Long carId,Long serviceId,String date,String status){this.id=id;this.customerName=customerName;this.phone=phone;this.carId=carId;this.serviceId=serviceId;this.date=date;this.status=status;}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public Long getCarId(){return carId;} public void setCarId(Long v){carId=v;}
 public Long getServiceId(){return serviceId;} public void setServiceId(Long v){serviceId=v;}
 public String getDate(){return date;} public void setDate(String v){date=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
