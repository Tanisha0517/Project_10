package com.rays.config;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.exception.JDBCConnectionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.CannotCreateTransactionException;
import org.springframework.web.filter.OncePerRequestFilter;

import com.rays.common.UserContext;
import com.rays.common.UserContextHolder;
import com.rays.dto.UserDTO;
import com.rays.service.JWTUserDetailsService;

@Component
public class JWTRequestFilter extends OncePerRequestFilter {

	@Autowired
	private JWTUtil jwtUtil;

	@Autowired
	private JWTUserDetailsService jwtUserDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		final String authorizationHeader = request.getHeader("Authorization");

		System.out.println("JWT Token ======>>>>> " + authorizationHeader);

		if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {

			System.out.println("JWT Token ======>>>>> iiiiinnnnnn");

			String jwtToken = authorizationHeader.substring(7);

			try {

				String loginId = jwtUtil.extractLoginId(jwtToken);

				if (!jwtUtil.validateToken(jwtToken, loginId)) {
					throw new Exception("Invalid JWT token");
				}

				if (loginId != null && SecurityContextHolder.getContext().getAuthentication() == null) {

					UserDetails userDetails = jwtUserDetailsService.loadUserByUsername(loginId);

					UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
							userDetails, null, userDetails.getAuthorities());

					authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

					SecurityContextHolder.getContext().setAuthentication(authenticationToken);
				}

//				UserDTO dto = new UserDTO();
//				dto.setLoginId(loginId);
//
//				System.out.println("request filter: " + dto.getLoginId());
//
//				UserContext context = new UserContext(dto);
//
//				// ThreadLocal me set
//				UserContextHolder.setContext(context);

				UserDTO dto = new UserDTO();

				dto.setLoginId(loginId);

				// Extract userId from JWT token
				Long userId = jwtUtil.extractUserId(jwtToken);
				dto.setId(userId);

				System.out.println("request filter userId: " + dto.getId());

				UserContext context = new UserContext(dto);
				UserContextHolder.setContext(context);

			} catch (Exception e) {

				if (e instanceof CannotCreateTransactionException || e instanceof DataAccessResourceFailureException
						|| e instanceof JDBCConnectionException) {

					response.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
					response.setContentType("application/json");

					response.getWriter().write(
							"{\"success\":false,\"message\":\"Database server down!! Please try again later.\"}");

				} else {

					response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
					response.getWriter()
							.write("{\"success\":false,\"message\":\"Token is invalid... plz login again..!!\"}");
				}

				return;
			}
		}
		filterChain.doFilter(request, response);
	}
}