package com.Restfulservices.rest_api.user;

import jakarta.validation.Valid;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.ZoneId;
import java.util.List;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
//import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
//import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
public class UserResource {
    private UserDaoServ userDao;
    public UserResource(UserDaoServ userDao) {
        this.userDao = userDao;
    }
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userDao.findall();
    }
//    @GetMapping("/users/{id}")
//    public User getUserById(@PathVariable  int id) {
//        User user = userDao.findById(id);
//        if (user == null) {
//            throw new UserNotFoundException("User not found"+id);
//        }
//        return user;
//    }
@GetMapping("/users/{id}")
/* mainly used for the retrive to get the all links in the particular end point of restapi

 */
public EntityModel<User> retrieveUser(@PathVariable int id) {
    User user = userDao.findById(id);

    if(user==null)
        throw new UserNotFoundException("id:"+id);

    EntityModel<User> entityModel = EntityModel.of(user);

    WebMvcLinkBuilder link =  linkTo(methodOn(this.getClass()).getAllUsers());
    entityModel.add(link.withRel("all-users"));

    return entityModel;
}
    @PostMapping("/users")
    public ResponseEntity<Object> createUser(@Valid   @RequestBody User user) {

        User savedUser = userDao.save(user);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedUser.getId())
                .toUri();
        userDao.save(user);
        return ResponseEntity.created(location).build();
    }
    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable int id) {
        userDao.deleteById(id);
    }
}
