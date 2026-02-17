//package com.testing.demo.security;
//
//import com.testing.demo.domain.User;
//import com.testing.demo.feature.user.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//@RequiredArgsConstructor
//public class CustomUserDetailsService implements UserDetailsService {
//    private final UserRepository userRepository;
//    @Override
//    public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {
//        User user=userRepository.findByUsernameOrEmail(usernameOrEmail,usernameOrEmail).orElseThrow(() -> new UsernameNotFoundException("User not found"));
//
//        CustomUserDetails customUserDetails=new CustomUserDetails();
//        customUserDetails.setUser(user);
//
//        return customUserDetails;
//    }
//
//
//}
