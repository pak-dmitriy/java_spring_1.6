package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;


public class MainApp {
   public static void main(String[] args) throws SQLException {
      AnnotationConfigApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);

      userService.add(new User("Vova", "Kim", "kim@mail.ru", new Car("Moskvich", 3)));
      userService.add(new User("Dima", "Pak", "pak@mail.ru", new Car("Lada", 5)));
      userService.add(new User("Vasya", "Sin", "sin@mail.ru", new Car("Mazda", 7)));
      userService.add(new User("Lera", "Li", "li@mail.ru", new Car("Toyota", 9)));

      List<User> users = userService.listUsers();
      for (User user : users) {
         System.out.println(user);
      }

      String searchModel = "Toyota";
      int searchSeries = 9;

      User foundUser = userService.getUserByCar(searchModel, searchSeries);
      if (foundUser != null) {
         System.out.println("Владелец машины: " + searchModel + " (серия: " + searchSeries + "): "
                 + foundUser.getFirstName() + " " + foundUser.getLastName());
      }else{
         System.out.println("Пользователь не найден");
      }




      for (User user : users) {
         System.out.println("Id = "+user.getId());
         System.out.println("First Name = "+user.getFirstName());
         System.out.println("Last Name = "+user.getLastName());
         System.out.println("Email = "+user.getEmail());
         System.out.println();
      }

      context.close();
   }
}
