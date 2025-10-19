package com.example.authorizationservice.service;

import com.example.authorizationservice.entitys.Users;
import com.example.authorizationservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Component("userDetailsService")
@Service
@RequiredArgsConstructor
public class UserDetailsCustom implements UserDetailsService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // lấy tk, mk ở db ra để set vào
        // mật khẩu lưu ở db phải là đã encode
        Users users = new Users();
        try{
            users = userRepository.findUserByUsername(username);
        }catch (Exception e){
            throw new UsernameNotFoundException(e.getMessage());
        }
//        String pw = this.passwordEncoder.encode("1");
        return new User(
                users.getUsername(),
                users.getPasswordHash(),// mật khẩu này là 123456 đã mã hóa, rồi spring sẽ check cái mk truyền vào với thằng này
                // mật khẩu truyền vào là "123456" , việc so sánh spring làm =))
                Collections.singletonList(new SimpleGrantedAuthority(users.getRole()))
        );
    }


}
