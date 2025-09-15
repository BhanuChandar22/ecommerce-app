package app.rodistaa.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.rodistaa.dto.UserLoginRequest;
import app.rodistaa.dto.UserRequest;
import app.rodistaa.dto.UserResponse;
import app.rodistaa.entity.UserEntity;
import app.rodistaa.repo.UserRepository;
import app.rodistaa.util.RandomPasswordGenerator;

@Service
public class UserAuthServiceImpl implements UserAuthService {
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private UserRepository persist;

	@Override
	public UserResponse saveUser(UserRequest userReq) {
		UserEntity userEntity = mapper.map(userReq, UserEntity.class);
		userEntity.setPassword(RandomPasswordGenerator.generatePassword());
		UserEntity savedUser = persist.save(userEntity);
		UserResponse userResponse = mapper.map(savedUser, UserResponse.class);
		return userResponse;
	}

	@Override
	public UserResponse authenticateUser(UserLoginRequest req) {
		System.out.println("user data in service : "+req);
		Optional<UserEntity> user = persist.findByEmail(req.getEmail());
		System.out.println("db data in service : "+user);
		UserResponse userResp = mapper.map(user, UserResponse.class);
		
		if(user.get().getPassword().equals(req.getPassword()))
			return userResp;
		else 
			return null;
	}
}
