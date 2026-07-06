package jm.task.core.jdbc;
import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;
import jm.task.core.jdbc.util.Util;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();

        userService.createUsersTable(); //создаем табл

        userService.saveUser("Andrey", "Pak", (byte) 27); //+ юзер
        userService.saveUser("Petr", "Choi", (byte) 32);  //+ юзер
        userService.saveUser("Oleg", "Yun", (byte) 33);   //+ юзер
        userService.saveUser("Elon", "Mask", (byte) 55);  //+ юзер

        List<User> users = userService.getAllUsers();
        System.out.println("Список всех пользователей из базы данных");
        for (User user : users) {
            System.out.println(user); // получаем всех юзеров из бд
        }

        userService.cleanUsersTable(); //очищаем табл

        userService.dropUsersTable(); // удаляем табл

        System.out.println("Выполнено");



    }
}
