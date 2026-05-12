package mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface UserMapper {
    int insertUser(User user);
    User findByUsername(String username);
	List<User> findAll();
	User findById(int id);
	int deleteById(int id);
	int update(User upuser);
    
    
}