package jsp.apphox.task.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import jsp.apphox.task.dto.ResponseStructure;
import jsp.apphox.task.entity.Users;
import jsp.apphox.task.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;
	
	//Create Users
	public ResponseStructure<Users> addUsers(Users users){
		ResponseStructure<Users> res=new ResponseStructure<Users>();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Users Created");
		res.setData(userRepository.save(users));
		return res;
	}
	
	
}
