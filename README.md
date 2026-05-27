# Task 3 - Pattern: Factory

Створено інтерфейс `DatabaseConnector` з методами:

- `connect()`
- `disconnect()`

Реалізації:

- `PostgresConnector`
- `MySQLConnector`
- `MongoConnector`

Клас `DatabaseConnectorFactory` отримує `String type` і повертає потрібний конектор.

Якщо передано невідомий тип, фабрика кидає `IllegalArgumentException`.

