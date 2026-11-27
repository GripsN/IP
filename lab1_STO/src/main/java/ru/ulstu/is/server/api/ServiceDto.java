package ru.ulstu.is.server.api;

public class ServiceDto {
    private Long id;
    private String name;
    private String description;
    private Integer price;
    private Integer durationMinutes;
    public ServiceDto() {}
    public ServiceDto(Long id, String name, String description, Integer price, Integer durationMinutes) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.durationMinutes = durationMinutes;
    }
    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public String getName() { return name; }
    public void setName(String value) { this.name = value; }
    public String getDescription() { return description; }
    public void setDescription(String value) { this.description = value; }
    public Integer getPrice() { return price; }
    public void setPrice(Integer value) { this.price = value; }
    public Integer getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Integer value) { this.durationMinutes = value; }
}
