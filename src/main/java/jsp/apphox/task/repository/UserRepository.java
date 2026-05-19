package jsp.apphox.task.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jsp.apphox.task.entity.Users;

public interface UserRepository extends JpaRepository<Users, Integer>{
	
	@Query("update Users u set u.Profile=?1 where u.id=?2")
	Optional<Users> updateProfile(String profile,Integer id);
	
	@Query("select u from Users u where u.name=?1")
	List<Users> searchUsers(String name);
	
	@Query("update Users u set u.address=?1 where u.id=?2")
	Optional<Users> updateAddress(String address,Integer id);
}
