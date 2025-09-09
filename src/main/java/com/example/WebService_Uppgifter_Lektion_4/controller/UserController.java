package com.example.WebService_Uppgifter_Lektion_4.controller;


import org.springframework.web.bind.annotation.*;
import com.example.WebService_Uppgifter_Lektion_4.model.user;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

//@ResponseBody //Sends a result (JSON/HTML)
//@Component // Enables naming of stereotype annotations (service, repository, rescontroller) Activation of class pathscanning
//@Controller // Is a specialized @Component for classpath scanning and mapping
@RestController //Contains @ResponseBody & Controller
public class UserController {

    List<user> userList = new ArrayList<>(

            List.of(
                    new user("Benny","456",true),
                    new user("Frida","123",true),
                    new user("Olle","rty",true),
                    new user("Arvid","qwe",true)
            )

    );

    @GetMapping("/v1/userList")
    public List<user> getUserList() {

        return userList;
    }

    //Requestparam Vs PathVaraiable
    //RequestParam when the value is optional
    // Example: localhost:8080/products/shirts?color=blue

    //Pathvariable when the value is required to proceed
    //Example: localhost:8080/auth/userId/13231/processPayment/
    @DeleteMapping("/v1/{username}")
    public user deleteUser(@PathVariable("username") String username) {

        user customUserToBeDeleted;

        for (int i = 0; i < userList.size(); i++) {
            if (Objects.equals(userList.get(i).username(), username)) {
                customUserToBeDeleted = userList.get(i);
                userList.remove(customUserToBeDeleted);

                return customUserToBeDeleted;
            }
        }
        return null;
    }
}