public class Main {
    public static void main(String[] args) {
        DatabaseConnectorFactory factory = new DatabaseConnectorFactory();

        useConnector(factory, "postgres");
        useConnector(factory, "mysql");
        useConnector(factory, "mongo");

        try {
            factory.createConnector("oracle");
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private static void useConnector(DatabaseConnectorFactory factory, String type) {
        DatabaseConnector connector = factory.createConnector(type);
        connector.connect();
        connector.disconnect();
    }
}
