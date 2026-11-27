# Лабораторная №2 — изменения

- CarEntity: добавлен `BodyType` (тип кузова). В CarRq и CarRs поле `bodyType` обязательно.
- UserEntity: username, email, role; роли CLIENT, EMPLOYEE, ADMIN.
- REST CRUD пользователей: `/api/1.0/users` (GET, POST, PUT, DELETE).
- Новые пользователи автоматически получают CLIENT. Изменение роли и вход в систему пока не реализованы.
- Пароли намеренно не хранятся: это учебная модель профиля, **не система авторизации**. В будущих лабораторных потребуется Spring Security, хеширование паролей и защита административных операций.
- Данные по-прежнему хранятся в MapRepository и исчезают при перезапуске.

## Проверка Swagger
POST /api/1.0/cars: `{ "brand":"Audi", "model":"A4", "plateNumber":"А555АА73", "year":2017, "bodyType":"SEDAN" }`
POST /api/1.0/users: `{ "username":"ivan", "email":"ivan@example.com" }`

## Запуск
`./gradlew.bat clean test` затем `./gradlew.bat bootRun` из папки lab2_STO.
