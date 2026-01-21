//package com.library.library_management.model;
//
//import java.util.*;
//import java.util.stream.Collectors;
//
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//
//public class UserPrincipal implements UserDetails{
//
//	private static final long serialVersionUID = 11L;
//	private User user;
//	
//	public UserPrincipal(User user) {
//		this.user = user;
//	}
//	
//	@Override
//	public Collection<? extends GrantedAuthority> getAuthorities() {
//		return new org.springframework.security.core.userdetails.User(
//	          user.getUserEmail(),
//	          user.getPassword(),
//	          Collections.singleton(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
//	  );
//	}
//
//	@Override
//	public String getPassword() {
//	
//		return user.getPassword();
//	}
//
//	@Override
//	public String getUsername() {
//		
//		return user.getUsername();
//	}
//	
//	@Override
//	public boolean isAccountNonExpired() { return true; }
//
//	@Override
//	public boolean isAccountNonLocked() { return true; }
//
//	@Override
//	public boolean isCredentialsNonExpired() { return true; }
//
//	@Override
//	public boolean isEnabled() { return true; }
//
//}
//
//
//
//
////@Override
////public Collection<? extends GrantedAuthority> getAuthorities() {
////	return user.getRoles().stream()
////            .map(role -> new SimpleGrantedAuthority(role.getName()))
////            .collect(Collectors.toList());
////	return Collections.singleton(new SimpleGrantedAuthority("USER"));
//
//
////return new org.springframework.security.core.userdetails.User(
////user.getUserEmail(),
////user.getPassword(),
////List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
////);
//
