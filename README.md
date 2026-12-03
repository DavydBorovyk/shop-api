# Shop API

REST-застосунок до лабораторної роботи №3 з бази даних Shop (SQL Server).
Back-end: Spring Boot, front-end: HTML + JavaScript.

## Технології

- Java 17, Maven
- Spring Boot 4.0.9 (Spring Web MVC, Spring JDBC / JdbcTemplate)
- Microsoft SQL Server 2022 Express, драйвер mssql-jdbc
- springdoc-openapi 3.0.3 (Swagger UI)
- HTML, CSS, JavaScript (fetch API)

## Запуск

1. Створити базу Shop та об'єкти з лабораторних робіт 1-2 (таблиці, функції, процедури, тригери).
2. Створити логін shop_app з доступом до бази Shop.
3. Задати змінну середовища SHOP_DB_PASSWORD (пароль логіна shop_app).
4. Запустити ShopApiApplication.
5. Відкрити http://localhost:8080 (сторінка) або http://localhost:8080/swagger-ui/index.html (Swagger).

## Основні ендпоінти

| Метод | Адреса | Призначення |
|---|---|---|
| GET | /api/goods | список товарів |
| GET | /api/goods/{id} | товар, його відділ і продажі |
| POST | /api/sales | процедура usp_ins_sale |
| POST | /api/departments/{id}/reduce-prices?percent= | процедура usp_reduce_prices |
| GET | /api/functions/count-goods?price= | скалярна функція count_goods |
| GET | /api/functions/max-check?producer= | табличнa функція max_check_by_producer |

Помилки, згенеровані SQL Server (RAISERROR), повертаються клієнту з кодом 400 і текстом помилки.