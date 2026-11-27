# Лабораторная №3 — СТО «АВТОЛАЙН»

Основа: лабораторная №2. Тема: персистентность и Spring Data JPA.

## Запуск

В папке `lab3_STO`:

```powershell
.\gradlew.bat clean test
.\gradlew.bat bootRun
```

Swagger: http://localhost:8080/swagger-ui/index.html

H2 Console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:file:./data/avtoline`, пользователь `sa`, пароль пустой).

React: в другом терминале `cd front`, `npm install`, `npm run start`.

## Что изменилось

* `@Entity`, `@Table`, `@Id`, `@GeneratedValue` — таблицы и первичные ключи.
* `BookingEntity` связан с `CarEntity` и `ServiceEntity` через `@ManyToOne` и `@JoinColumn`; обратная сторона — `@OneToMany` с синхронизацией ссылок.
* `JpaRepository` вместо `MapRepository`.
* `@Transactional` в сервисах; чтение `readOnly=true`, изменения — обычные транзакции.
* `/api/1.0/reports/services?status=Новая` — количество записей и сумма цен услуг по каждой услуге; `/api/1.0/reports/cars?status=Новая` — количество записей по маркам. JPQL: WHERE, GROUP BY, COUNT, SUM, интерфейсные проекции.
* Файловая H2 сохраняет данные после перезапуска приложения; тесты используют отдельную H2 в памяти.
* Начальные данные добавляются только при пустых таблицах.

## Примечания

Если порт 8080 занят, остановите предыдущую лабораторную. H2 файл базы создаётся в `data/` относительно текущей папки запуска. Данные из предыдущей лабораторной (Map) автоматически не мигрируют.
