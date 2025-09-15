package app.rodistaa.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import app.rodistaa.dto.UserLoginRequest;
import app.rodistaa.dto.UserRequest;
import app.rodistaa.dto.UserResponse;
import app.rodistaa.service.UserAuthService;

@CrossOrigin(methods = {RequestMethod.GET,RequestMethod.POST,RequestMethod.DELETE})
@RestController
@RequestMapping("/user/auth")
public class UserAuthController {
	@Autowired
	private UserAuthService serv;

	@PostMapping("/reqister")
	public ResponseEntity<?> reqisterUser(@RequestBody UserRequest userRequest) {
		UserResponse userResponse = serv.saveUser(userRequest);
		return new ResponseEntity<UserResponse>(userResponse, HttpStatus.CREATED);
	}

	@PostMapping("/login")
	public ResponseEntity<?> loginUser(@RequestBody UserLoginRequest loginReq) {
		System.out.println("user data in con : "+loginReq);
		UserResponse user = serv.authenticateUser(loginReq);
		return (user != null) ? new ResponseEntity<UserResponse>(user, HttpStatus.OK):new ResponseEntity<String>("Invalid email/password :(",HttpStatus.UNAUTHORIZED);
	}

	/*	@Autowired
		private ProductRepository db;
		@PostMapping("/prods")
		public String insertProducts(@RequestBody List<ProductEntity> products) {
			db.saveAll(products);
	
			return "saved";
		}*/
}
