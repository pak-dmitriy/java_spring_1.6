package jm.task.core.jdbc.util;

import jm.task.core.jdbc.model.User;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Environment;

import org.hibernate.cfg.Configuration;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Util {
    private static final String URL = "jdbc:mysql://localhost:3306/example_schema";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";

    public static Connection getConnection() {
        Connection connection = null;
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Ошибка при подключении к базе данных:");
            e.printStackTrace();
        }
        return connection;
    }

    public static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                Configuration configuration = new Configuration();

                Properties settings = new Properties();
                settings.put(Environment.DRIVER, "com.mysql.cj.jdbc.Driver"); // связка этого ключа с классом JDBC драйвера
                settings.put(Environment.URL, URL);
                settings.put(Environment.USER, USERNAME);
                settings.put(Environment.PASS, PASSWORD);
                settings.put(Environment.DIALECT, "org.hibernate.dialect.MySQL8Dialect"); // установка правил и стандартов от MySQL 8

                settings.put(Environment.SHOW_SQL, "true"); // вкл режим отображения SQL в консоли

                configuration.setProperties(settings); // грузим все настройки внутрь главного объекта конфига Hibernate
                configuration.addAnnotatedClass(User.class); // передаем класс User под управление Hibernate

                StandardServiceRegistryBuilder builder = new StandardServiceRegistryBuilder() // создаем сборщик реестра служб
                        .applySettings(configuration.getProperties()); // применяем к нему все свойства

                sessionFactory = configuration.buildSessionFactory(builder.build());
            } catch (Exception e) {
                System.out.println("Ошибка при создании SessionFactory");
                e.printStackTrace();

            }
        }
        return sessionFactory;
    }
}