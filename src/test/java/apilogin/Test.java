package apilogin;

import static org.junit.Assert.*;

import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import mapper.User;
import mapper.UserMapper;
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(
locations = { 
"file:src/main/resources/applicationContext.xml",
"file:src/main/webapp/WEB-INF/dispatcher-servlet.xml"
}
)
public class Test {
	
	@Autowired
	UserMapper usermapper;
	
	@org.junit.Test
	public void test() {
		//System.out.println("usermapper:"+usermapper);
		
		//password적용
		BCryptPasswordEncoder bpe=new BCryptPasswordEncoder();
		//아래의 코드 주석처리 후 findByUsername을 실행하면 테스트모드 일때는 입력된 내용이 초기화됨		
		String epw=bpe.encode("1234");
		User user=new User(0, "testuser", "id", "password", "e@e.email"); 
		usermapper.insertUser(user);
				
		//System.out.println(usermapper.findByUsername("testuser"));
		User user2=usermapper.findByUsername("testuser");
		System.out.println(bpe.matches("5678",user2.getPassword()));
	}

}