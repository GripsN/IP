package ru.ulstu.is.server.api;
public class CarDto {
 private Long id;
 private String brand;
 private String model;
 private String plateNumber;
 private Integer year;
 public CarDto() {}
 public CarDto(Long id,String brand,String model,String plateNumber,Integer year){this.id=id;this.brand=brand;this.model=model;this.plateNumber=plateNumber;this.year=year;}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getBrand(){return brand;} public void setBrand(String v){brand=v;}
 public String getModel(){return model;} public void setModel(String v){model=v;}
 public String getPlateNumber(){return plateNumber;} public void setPlateNumber(String v){plateNumber=v;}
 public Integer getYear(){return year;} public void setYear(Integer v){year=v;}
}
