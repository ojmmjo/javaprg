package users;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

	public JwtAuthenticationFilter() {
		System.out.println("*********JWTAUTH OBJECT GEN!!!***********");
	}
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain)
                                    throws ServletException, IOException, java.io.IOException {
    	//옵션바로 통과
    	if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
    	    chain.doFilter(request, response);
    	    return;
    	}
    	
    	//let response=await fetch("http://localhost:8888/api/auth/me",
    	//{headers:{Authorization:`Bearer ${accessToken}`}});
        String header = request.getHeader("Authorization");
        //Authorization 헤더 확인
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            //토큰확인
            System.out.println("recv token:"+token);
            //토큰을 이용하여 유틸에서 사용자정보를 확인 가능
            String username = JwtUtil.getUsername(token);
            System.out.println("username:"+username);
            //null이 아닐 경우에는 토큰이 정상적이므로 전역인증정보를 저장하는 context에 저장
            if (username != null) {
                UsernamePasswordAuthenticationToken auth =
                    new UsernamePasswordAuthenticationToken(
                        username, null, new ArrayList<>());

                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        
			chain.doFilter(request, response);
		
    }
}