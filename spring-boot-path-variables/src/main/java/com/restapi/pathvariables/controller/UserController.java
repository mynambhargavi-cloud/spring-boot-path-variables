package com.restapi.pathvariables.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.restapi.pathvariables.entity.UsersInformation;
import com.restapi.pathvariables.request.UserSignUpRequest;
import com.restapi.pathvariables.response.ApiResponse;
import com.restapi.pathvariables.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public String createUser(@Valid @RequestBody UserSignUpRequest request) {

        return userService.createUser(request);
    }
    
    @PostMapping("/signupstatuscodes")
    public ResponseEntity<String> createUserResponse(
            @Valid @RequestBody UserSignUpRequest request) {

        String response = userService.createUser(request);

        if (response.equals("Email already exists")) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(response);
        }

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
    
    @GetMapping("/loadAllUsers")
    public List<UsersInformation> getAllUsers() {

        return userService.getAllUsers();		
    }
    
    @GetMapping("/allusers_Statuscodes")
    public ResponseEntity<List<UsersInformation>> getAllUserss() {

        List<UsersInformation> users =
                userService.getAllUsers();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(users);
    }
    //headers
    @GetMapping("/allusers")
    public ResponseEntity<?> getAllUsers(
            @RequestHeader("pass") String password) {

        if (!password.equals("123")) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid Password");
        }

        return ResponseEntity.ok(userService.getAllUsers());
    }
    //headers using response class
    @GetMapping("/allusers_Specific_Response_body")
    public ResponseEntity<ApiResponse> getAllUsersUsing_Specific_response_body(
            @RequestHeader("pass") String password) {

        ApiResponse response = new ApiResponse();

        // Invalid Password
        if (!password.equals("123")) {

            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setMessage("Invalid Password");
            response.setData(null);

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(response);
        }

        // Success
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Users fetched successfully");
        response.setData(userService.getAllUsers());

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
    //http://localhost:9898/restapi-pathvariable/users/12
    @GetMapping("/{id}")
    public String getUser(@PathVariable int id) {

        return "User Id is : " + id;
    }
    //http://localhost:9090/pathvariables/users/101/Bhargavi
    @GetMapping("/{id}/{name}")
    public String getUserDetails(@PathVariable int id,
                                 @PathVariable String name) {

        return "Id : " + id + " Name : " + name;
    }
    
    @GetMapping("/userinfo/{emailId}")
    public UsersInformation getUserDetailsbyid(@PathVariable(name="emailId") String emailId) {

        return userService.getUserByEmailId(emailId);
    }
    
    @GetMapping("/userinfobymailid_Statuscode")
    public ResponseEntity<?> getUserByEmail(
            @RequestParam String emailId) {

        UsersInformation user =
                userService.getUserByEmailId(emailId);

        if (user == null) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("User not found");
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(user);
    }
    @GetMapping("/usersinfo/{city}")
    public List<UsersInformation> getUserDetailsbycity(
            @PathVariable String city) {

        return userService.getUserByCity(city);
    }
    
    //http://localhost:9898/restapi-pathvariable/users/usersinfobycity?city=hyd
    @GetMapping("/usersinfobycity")
    public List<UsersInformation> getUserDetailsbycityy(
            @RequestParam String city) {

        return userService.getUserByCity(city);
    }
    
    @GetMapping("/usersinfoByCity_Statusecodes")
    public ResponseEntity<?> getUserDetailsbycityyy(
            @RequestParam String city) {

        List<UsersInformation> users =
                userService.getUserByCity(city);

        if (users == null || users.isEmpty()) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("User not found");
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(users);
    }
    
    @GetMapping("/usersinfobycityandcountry")
    public List<UsersInformation> getUserDetailsbycityandCountry(
            @RequestParam String city,@RequestParam String country) {

        return userService.getUserByCityandcountry(city,country);
    }
    
    
    @GetMapping("/Consumer")
    public String getWelcomeMessage() {
    	
		return userService.Consumerr();
    }
}