package com.endava.littlehappiness.config.filters;

import java.io.IOException;

import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.service.impl.JWTService;
import com.endava.littlehappiness.service.impl.MyUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter{

	private final JWTService jwtService;
	private final ApplicationContext context;
	
	public JwtFilter(JWTService jwtService, ApplicationContext context)
	{
		this.context = context;
		this.jwtService = jwtService;
	}
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String authHeader = request.getHeader(ConstantLiterals.AUTHORIZATION_HEADER.getValue());
		String token = null;
		String emailOrMobile = null;
		
		if(authHeader!=null && authHeader.startsWith(ConstantLiterals.BEARER_SPACE.getValue())) {
			token = authHeader.substring(7);
			emailOrMobile = jwtService.extractEmailOrMobileNo(token);
		}
		
		if(emailOrMobile!=null && SecurityContextHolder.getContext().getAuthentication()==null)
		{
			UserDetails userDetails = context.getBean(MyUserDetailsService.class).loadUserByUsername(emailOrMobile);
			if(jwtService.validateToken(token, userDetails))
			{
				UsernamePasswordAuthenticationToken authenticationToken= 
				new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
				authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authenticationToken);
			}
		}
		filterChain.doFilter(request, response);
	}
}
