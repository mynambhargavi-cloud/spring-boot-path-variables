package com.restapi.pathvariables.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.restapi.pathvariables.entity.UsersInformation;
import com.restapi.pathvariables.repository.UserRepository;
import com.restapi.pathvariables.request.UserSignUpRequest;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public String createUser(UserSignUpRequest userSignUpRequest) {
    	
    	 if (userRepository.existsByEmailId(userSignUpRequest.getEmailId())) {

             return "Email already exists";
         }

        UsersInformation info = new UsersInformation();

        info.setEmailId(userSignUpRequest.getEmailId());
        info.setName(userSignUpRequest.getName());
        info.setMobileNumber(userSignUpRequest.getMobileNumber());
        info.setPassword(userSignUpRequest.getPassword());
        info.setAge(userSignUpRequest.getAge());
        info.setCity(userSignUpRequest.getCity());
        info.setGender(userSignUpRequest.getGender());
        info.setQualification(userSignUpRequest.getQualification());
        info.setCountry(userSignUpRequest.getCountry());

        userRepository.save(info);

        return "User Created Successfully";
    }
    public UsersInformation getUserByEmailId(String emailId) {

        return userRepository.findById(emailId).orElse(null);
    }
    public List<UsersInformation> getUserByCity(String city) {

        return userRepository.findByCity(city);
    }
	public List<UsersInformation> getUserByCityandcountry(String city, String country) {
		// TODO Auto-generated method stub
		return userRepository.findByCityAndCountry(city,country);
	}
	public List<UsersInformation> getAllUsers() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}
	
	public String Consumerr()
	{
		String url="http://localhost:8999/restapi/rest/welcome";
		RestTemplate restTemplate=new RestTemplate();
		String response = restTemplate.getForObject(
                url,
                String.class);

        return response;
		
	}
}