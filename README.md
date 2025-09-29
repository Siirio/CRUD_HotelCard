# Hotel Management System

Система управления отелями для бэк-офиса туроператора, реализованная на Spring Boot с использованием принципов MVC и REST API.

## Функциональность

- ✅ Просмотр списка всех отелей
- ✅ Добавление нового отеля
- ✅ Просмотр детальной информации об отеле
- ✅ Редактирование информации об отеле (через PUT-запрос с JSON)
- ✅ Удаление отеля
- ✅ RESTful API с полной документацией Swagger
- ✅ Валидация данных
- ✅ Обработка ошибок

## Технологии

- **Java 21**
- **Spring Boot 3.5.6**
- **Spring Data JPA**
- **PostgreSQL**
- **Thymeleaf**
- **Bootstrap 5**
- **Swagger/OpenAPI 3**
- **Docker**

## Структура проекта

```
src/
├── main/
│   ├── java/com/example/CRUD_HotelCard/
│   │   ├── config/
│   │   │   └── SwaggerConfig.java          # Конфигурация Swagger
│   │   ├── controller/
│   │   │   ├── HomeController.java         # Корневой контроллер
│   │   │   └── HotelController.java        # Основной контроллер
│   │   ├── model/
│   │   │   └── Hotel.java                  # Сущность отеля
│   │   ├── repository/
│   │   │   └── HotelRepository.java        # Репозиторий
│   │   ├── service/
│   │   │   └── HotelService.java           # Сервисный слой
│   │   └── CrudHotelCardApplication.java   # Главный класс
│   └── resources/
│       ├── templates/                      # HTML шаблоны
│       │   ├── index.html                  # Главная страница
│       │   ├── hotel-details.html          # Страница отеля
│       │   └── error.html                  # Страница ошибок
│       └── application.properties          # Конфигурация
├── docker-compose.yml                      # Docker конфигурация
└── pom.xml                                 # Maven зависимости
```

## Запуск приложения

### 1. Запуск базы данных

```bash
docker-compose up -d
```

### 2. Запуск приложения

```bash
./mvnw spring-boot:run
```

Или через Maven:

```bash
mvn spring-boot:run
```

### 3. Доступ к приложению

- **Веб-интерфейс**: http://localhost:8080
- **API документация (Swagger)**: http://localhost:8080/swagger-ui.html
- **API endpoints**: http://localhost:8080/hotels/api

## API Endpoints

### REST API

| Метод | Endpoint | Описание |
|-------|----------|----------|
| GET | `/hotels/api` | Получить все отели |
| GET | `/hotels/api/{id}` | Получить отель по ID |
| POST | `/hotels/api` | Создать новый отель |
| PUT | `/hotels/api/{id}` | Обновить отель |
| DELETE | `/hotels/api/{id}` | Удалить отель |

### Web Endpoints

| Метод | Endpoint | Описание |
|-------|----------|----------|
| GET | `/` | Перенаправление на главную |
| GET | `/hotels/` | Главная страница со списком отелей |
| GET | `/hotels/{id}` | Страница конкретного отеля |
| POST | `/hotels/` | Создание отеля (из формы) |
| POST | `/hotels/{id}/delete` | Удаление отеля |

## Примеры использования API

### Создание отеля

```bash
curl -X POST http://localhost:8080/hotels/api \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Гранд Отель",
    "description": "Роскошный отель в центре города",
    "stars": 5
  }'
```

### Обновление отеля

```bash
curl -X PUT http://localhost:8080/hotels/api/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Гранд Отель Премиум",
    "description": "Обновленное описание",
    "stars": 5
  }'
```

### Получение всех отелей

```bash
curl http://localhost:8080/hotels/api
```

## Модель данных

### Hotel

| Поле | Тип | Описание | Ограничения |
|------|-----|----------|-------------|
| id | Long | Уникальный идентификатор | Автогенерируемый |
| name | String | Название отеля | Обязательное, до 255 символов |
| description | String | Описание отеля | До 1000 символов |
| stars | Integer | Количество звёзд | От 1 до 5 |

## Особенности реализации

1. **MVC архитектура**: Четкое разделение на Model, View, Controller
2. **RESTful API**: Соответствие принципам REST
3. **Валидация**: Использование Bean Validation
4. **Обработка ошибок**: Глобальная обработка исключений
5. **Документация**: Полная документация API через Swagger
6. **Современный UI**: Bootstrap 5 с адаптивным дизайном
7. **PUT запросы**: Редактирование через JavaScript и JSON

## Требования

- Java 21+
- Maven 3.6+
- Docker и Docker Compose
- PostgreSQL (через Docker)

## Лицензия

MIT License
