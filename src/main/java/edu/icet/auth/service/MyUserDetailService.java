package edu.icet.auth.service;

import edu.icet.auth.model.User;
import edu.icet.auth.model.UserPricipal;
import edu.icet.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
@Primary
public class MyUserDetailService implements UserDetailsService {

    @Autowired
    private UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
         User user= repository.findByUserName(username);

         if(user==null){
             System.out.println("User Not Found");
             throw new UsernameNotFoundException("User not Found!!");

         }
         return  new UserPricipal(user);
    }
}
