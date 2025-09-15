package app.rodistaa.service;

import app.rodistaa.dto.UserLoginRequest;
import app.rodistaa.dto.UserRequest;
import app.rodistaa.dto.UserResponse;

public interface UserAuthService {
	public UserResponse saveUser(UserRequest userReq);
	public UserResponse authenticateUser(UserLoginRequest req);
}
