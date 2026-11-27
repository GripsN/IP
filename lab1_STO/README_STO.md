# Лабораторная №1 — СТО «АВТОЛАЙН»

Учебный REST API на Spring Boot + React. Предметная область: услуги автосервиса и записи клиентов на обслуживание.

## Запуск (Java 21/25 и Node.js)

1. В папке проекта: ` .\gradlew.bat bootRun ` (PowerShell).
2. Swagger: http://localhost:8080/swagger-ui/index.html
3. В другом терминале: `cd front`, `npm install`, `npm run start`.
4. Сайт: http://localhost:5173
5. Проверить создание, изменение и удаление услуги и записи.

## REST API

GET/POST `/api/1.0/services`; GET/PUT/DELETE `/api/1.0/services/{id}`.
GET/POST `/api/1.0/bookings`; GET/PUT/DELETE `/api/1.0/bookings/{id}`.

DTO: `ServiceDto`, `BookingDto`; контроллеры: `ServiceController`, `BookingController`.
Связь записи с услугой по `serviceId`. В примере данные хранятся в памяти и сбрасываются после перезапуска. Фотографии и оплата не реализованы.

## Для защиты

Объяснить HTTP методы GET/POST/PUT/DELETE, DTO, `@RestController`, `@RequestBody`, `@PathVariable`, коллекции, CORS, Swagger, работу React с REST API.

Примечание: это новая предметная область на базе структуры первой лабораторной, а не многослойная архитектура лабораторной №2.
