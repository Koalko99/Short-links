# Simple short-url service

### Preparation

Create postgres db schema via [schema.sql](/src/main/java/com/project/short_link/schema.sql) and set db name, user and password in [application.yml](/src/main/resources/application.yml)

### Build

Compile project:
```
mvn clean package
mvn spring-boot:run
```

### API

In order to use API for shortening links you need to send payload on `/api/shorten`

```
{
    "url": "your_url"
}
```

Returned data:
```
{
    "shortUrl": "http://localhost:8080/api/vuZAj7"
}