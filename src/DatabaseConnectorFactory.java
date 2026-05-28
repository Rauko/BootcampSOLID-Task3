public class DatabaseConnectorFactory {
    public DatabaseConnector createConnector(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Database type cannot be null");
        }

        switch (type.toLowerCase()) {
            case "postgres":
                return new PostgresConnector();
            case "mysql":
                return new MySQLConnector();
            case "mongo":
                return new MongoConnector();
            default:
                throw new IllegalArgumentException("Unknown database type: " + type);
        }
    }
}
