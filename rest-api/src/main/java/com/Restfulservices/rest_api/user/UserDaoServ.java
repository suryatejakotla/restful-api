package com.Restfulservices.rest_api.user;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Component
public class UserDaoServ {
    private static List<User> users = new ArrayList<User>();
    private static int counter = 0;

    static {
        users.add(new User(++counter,"kim" , LocalDate.now().minusYears(20)));
        users.add(new User(++counter,"tim" , LocalDate.now().minusYears(25)));
        users.add(new User(++counter,"mim" , LocalDate.now().minusYears(30)));
    }
    public List<User> findall() {
        return users;
    }
    public User findById(int id) {
        Predicate<User> predicate = u -> u.getId() == id;
        return users.stream().filter(predicate).findFirst().orElse(null);
    }
    public User save(User user) {
        user.setId(++counter);
        users.add(user);
        return user;
    }

    public void deleteById(int id) {
        Predicate<User> predicate = u -> u.getId() == id;
        users.removeIf(predicate);
    }
}