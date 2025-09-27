package nirmalya.aatithya.restmodule.auth.controllers;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.jsonwebtoken.ExpiredJwtException;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.security.config.JwtTokenUtil;
import nirmalya.aatithya.restmodule.service.JwtUserDetailsService;

@RestController
@RequestMapping(value = "api")
public class AuthController {
	@Autowired
	private JwtUserDetailsService jwtUserDetailsService;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;
	
	@PostMapping("/authourizeuser")
	public JsonResponse<UserDetails> Authourize(HttpServletRequest request) {
		String AuthKey = request.getHeader("Authorization");
		String jwtToken = AuthKey.substring(7);
		JsonResponse<UserDetails> response = new JsonResponse<UserDetails>();
		String username = "";
		try {
			username = jwtTokenUtil.getUsernameFromToken(jwtToken);
			UserDetails userDetails = this.jwtUserDetailsService.loadUserByUsername(username);
			// if token is valid configure Spring Security to manually set
			// authentication
			if (jwtTokenUtil.validateToken(jwtToken, userDetails)) {
				response.setBody(userDetails);
				response.setMessage("Authourized");
				response.setCode("200");
			}
		} catch (IllegalArgumentException e) {
			System.out.println("Unable to get JWT Token");
			response.setBody(null);
			response.setMessage("Unable to get JWT Token");
			response.setCode("401");
		} catch (ExpiredJwtException e) {
			System.out.println("JWT Token has expired");
			response.setBody(null);
			response.setMessage("JWT Token has expired");
			response.setCode("401");
		} catch(Exception e) {
			response.setBody(null);
			response.setMessage(e.getMessage());
			response.setCode("401");
		}
		return response;
	}
}
