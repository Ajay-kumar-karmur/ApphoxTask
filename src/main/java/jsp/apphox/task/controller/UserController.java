package jsp.apphox.task.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jsp.apphox.task.dto.ResponseStructure;
import jsp.apphox.task.entity.Users;
import jsp.apphox.task.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	private UserService userService;
	
	//Add Users
	@PostMapping("/create")
	public ResponseEntity<ResponseStructure<Users>> createUser(@RequestBody Users user){
		return new ResponseEntity<ResponseStructure<Users>>(userService.addUsers(user),HttpStatus.CREATED);
	}
	
	
}
