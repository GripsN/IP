# Лабораторная работа №1 — REST API

Исправлено: GroupDto преобразован из record в обычный Java-класс с приватными полями и JavaBean-геттерами/сеттерами. Удалены генерируемые папки build, .gradle, node_modules.

## Запуск
1. Требуется JDK 21 или 25. В корне проекта: `gradlew.bat bootRun` (Windows).
2. Swagger UI: http://localhost:8080/swagger-ui/index.html
3. В папке `front`: `npm install`, затем `npm run start`.
4. Откройте http://localhost:5173.

REST: `/api/1.0/group`, `/api/1.0/student`; GET, POST, PUT, DELETE.

Важно: автоматическая проверка запуска приложения и ручное тестирование Swagger не проводились. Проверяйте работу CRUD и CORS перед сдачей.
