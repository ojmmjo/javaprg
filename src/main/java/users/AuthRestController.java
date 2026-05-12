package users;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mapper.User;
import memberapi.Member;

@RestController
@RequestMapping("/api/auth")
public class AuthRestController {

	@Autowired
	UserService userService;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	//테스트방법 : curl, vscode 썬더, postman
	//curl -X POST http://localhost:8888/api/auth/user -H "Content-Type:application/json" -d "{\"username\":\"user1\",\"password\":\"1234\",\"name\":\"홍길동\"}"                      
	//회원등록 /api/auth/user (post/입력)
	@PostMapping("user")
	public ResponseEntity<?> register(@RequestBody User user){
		try {
		userService.register(user);
		System.out.println(user);
		return ResponseEntity.ok(
				Map.of("result","success","message","회원가입완료")
		);
		}catch (Exception e) {
			return ResponseEntity.badRequest().body(
					Map.of("result","fail","message","회원가입실패")
			);
		}
		
	}
	//curl -X POST http://localhost:8888/api/auth/login -H "Content-Type:application/json" -d "{\"username\":\"user1\",\"password\":\"1234\"}"   
	@PostMapping("login")
	public ResponseEntity<?> login(@RequestBody User user){
		try {
			Authentication auth=authenticationManager
			.authenticate(
				new UsernamePasswordAuthenticationToken
				(user.getUsername(), user.getPassword())
			);
			//세션처리하는단어
			SecurityContextHolder.getContext().setAuthentication(auth);
			
			//user객체안에 username속성을 사용해도 되지만 UserDetails 객체를 이용하여
			//한번 더 username을 확인
			UserDetails userDetails=
					userService.loadUserByUsername(user.getUsername());
			System.out.println(userDetails);
			
			//jwt token생성하기
			String token=JwtUtil.generateToken(userDetails.getUsername());
			
			return ResponseEntity.ok(
				Map.of("result","success","message","로그인성공","token",token)
				);
			
		}catch (Exception e) {
			return ResponseEntity.badRequest().body(
					Map.of("result","fail","message","로그인실패")
			);
		}
	}
	@GetMapping("me")
	public ResponseEntity<?> getCurrenUser(Authentication authentication){
	String username = authentication.getName();
	return ResponseEntity.ok(
			Map.of("username",username));
			}
	
	
	     //전체보기
	@GetMapping("foods")  
	public ResponseEntity<?> getUsers() {
		System.out.println("user all print!!");
		try {
			List<User> list = service.getUsers();
			return ResponseEntity.ok(Map.of("status","seccess","message","전체조회성공","data",list));
			 
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(Map.of("status","fail","message","전체조회실패"));
			}
		return null;
	}
	
	@GetMapping("user/{id}")  
	public ResponseEntity<?> getUser(@PathVariable int id) {
		
		System.out.println("user detail print!!");
		try {
			User user = service.getUser(id);
			return ResponseEntity.ok(Map.of("status","seccess","message","회원조회성공","data",user));
			 
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(Map.of("status","fail","message","회원조회실패"));
			}
		
		
	}
	
	
	@PutMapping("user/{id}") 
	public ResponseEntity<?> putUser(@RequestBody User user) {
		System.out.println("member update!!");
		try {
			if(service.update(user)) {
				return ResponseEntity.ok(Map.of("status","seccess","message","회원수정성공"));
			}else {
				return ResponseEntity.badRequest().body(Map.of("status","fail","message","회원수정실패"));
			}
			
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(Map.of("status","fail","message","회원수정실패"));
		}	
	}
	@DeleteMapping("user/{id}") 
	public ResponseEntity<?> deleteUser(@PathVariable int id) {
		System.out.println("member delete!!");
		service.getdeleteUser(id);
		return ResponseEntity.ok(Map.of("status","seccess","message","삭제성공"));
	}
	
	
	
	

}