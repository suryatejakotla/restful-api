package com.Restfulservices.rest_api.jpa;

import com.Restfulservices.rest_api.user.Post;
import com.Restfulservices.rest_api.user.User;
import com.Restfulservices.rest_api.user.UserDaoServ;
import com.Restfulservices.rest_api.user.UserNotFoundException;
import jakarta.validation.Valid;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
//import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
//import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
public class UserJpaResource {

    private UserJpaRepo userJpaRepo;
    public UserJpaResource( UserJpaRepo userJpaRepo)
    {

        this.userJpaRepo = userJpaRepo;
    }
    @GetMapping("/jpa/users")
    public List<User> getAllUsers() {
        return userJpaRepo.findAll();
    }
//    @GetMapping("/users/{id}")
//    public User getUserById(@PathVariable  int id) {
//        User user = userDao.findById(id);
//        if (user == null) {
//            throw new UserNotFoundException("User not found"+id);
//        }
//        return user;
//    }

@GetMapping("/jpa/users/{id}")
/* mainly used for the retrive to get the all links in the particular end point of restapi

 */
public EntityModel<User> retrieveUser(@PathVariable int id) {
    Optional<User> user = userJpaRepo.findById(id);

    if(user.isEmpty())
        throw new UserNotFoundException("id:"+id);

    EntityModel<User> entityModel = EntityModel.of(user.get());

    WebMvcLinkBuilder link =  linkTo(methodOn(this.getClass()).getAllUsers());
    entityModel.add(link.withRel("all-users"));

    return entityModel;
}
    @PostMapping("/jpa/users")
    public ResponseEntity<Object> createUser(@Valid   @RequestBody User user) {

        User savedUser = userJpaRepo.save(user);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedUser.getId())
                .toUri();
        userJpaRepo.save(user);
        return ResponseEntity.created(location).build();
    }
    @DeleteMapping("/jpa/users/{id}")
    public void deleteUser(@PathVariable int id) {
        userJpaRepo.deleteById(id);
    }
    @GetMapping("/jpa/users/{id}/posts")
    public List<Post> retrievePostsForUser(@PathVariable int id) {
        Optional<User> user = userJpaRepo.findById(id);

        if(user.isEmpty())
            throw new UserNotFoundException("id:"+id);

        return user.get().getPosts();

    }

}
