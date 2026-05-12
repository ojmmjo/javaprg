package users;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import mapper.User;
import mapper.UserMapper;
import memberapi.Member;

@Repository
public class UserDAO {
	
	@Autowired
	UserMapper userMapper;

	public User findByUsername(String username) {
		return userMapper.findByUsername(username);
	}

	public int save(User user) {
		return userMapper.insertUser(user);
		
	}

	public List<User> findAll() {
		// TODO Auto-generated method stub
		return userMapper.findAll();
	}

	public User findById(int id) {
		// TODO Auto-generated method stub
		return userMapper.findById(id);
	}

	public int deleteById(int id) {
		// TODO Auto-generated method stub
		return userMapper.deleteById(id);
	}

	public int update(User user) {
		// TODO Auto-generated method stub
		return userMapper.update(user);
	}
	
}