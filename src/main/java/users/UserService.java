package users;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import mapper.User;
import memberapi.Member;

@Service
public class UserService implements UserDetailsService{
	@Autowired
	UserDAO userdao;
	
	@Autowired //applicationContext.xml파일에 bean으로 생성
	private BCryptPasswordEncoder pwe;
	
	public void register(User user) {
		//회원가입시 중복여부 확인, 비밀번호 암호화, 기타 설정(승인여부), 저장
		
		//회원가입시 중복여부 확인 //findByUsername을 이용하여 처리
		if(userdao.findByUsername(user.getUsername())!=null) {
			throw new RuntimeException("이미 존재하는 아이디입니다.");
		}		
		//비밀번호 암호화
		user.setPassword(pwe.encode(user.getPassword()));
		
		//저장
		userdao.save(user);
		
		//user.setName(null); //인증테이블에 별도로 처리(권한 부여)
		

	}
	
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
		User user = userdao.findByUsername(username);
		if (user == null) {
				throw new  UsernameNotFoundException("사용자 없음");
		}
		return org.springframework.security.core.userdetails.User
				.builder()
				.username(user.getUsername())
				.password(user.getPassword())
				.roles("USER")
				.build();
	}

	public List<User> getUsers() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}
	

	

}