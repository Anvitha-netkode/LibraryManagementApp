package com.library.library_management.service.service_implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.library.library_management.model.User;
import com.library.library_management.repository.UserRepository;
import com.library.library_management.model.UserPrincipal;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserRepository userRepository; 
    
    @Override
    public UserDetails loadUserByUsername(String userEmail) throws UsernameNotFoundException {
        User user = userRepository.findByUserEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + userEmail));

        return new org.springframework.security.core.userdetails.User(
              user.getUserEmail(),
              user.getPassword(),
              List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
      );
    }
}











//@Override
//public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//	
//	User user = repo.findByUsername(username);
//	
//	if(user == null) {
//		System.out.println("user not found");
//		throw new UsernameNotFoundException("user not found");
//	}
//	
//	return new UserPrincipal(user);
//}



//@Service
//public class UserDetailsServiceImpl implements UserDetailsService {
//
//    @Autowired
//    private UserRepository userRepository; 
//    
//    @Override
//    public UserDetails loadUserByUsername(String userEmail) throws UsernameNotFoundException {
//        User user = userRepository.findByUserEmail(userEmail)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + userEmail));
//
//        return new org.springframework.security.core.userdetails.User(
//                user.getUserEmail(),
//                user.getPassword(),
//                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
//        );
//    }
//}




//public class UserDetailsImpl implements UserDetails {
//
//    private final User user;
//
//    public UserDetailsImpl(User user) {
//        this.user = user;
//    }
//
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()));
//    }
//
//    @Override public String getUsername() { return user.getUsername(); }
//    @Override public String getPassword() { return user.getPassword(); }
//    @Override public boolean isAccountNonExpired() { return true; }
//    @Override public boolean isAccountNonLocked() { return true; }
//    @Override public boolean isCredentialsNonExpired() { return true; }
//    @Override public boolean isEnabled() { return true; }
//}


