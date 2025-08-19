package in.bm.SpringbootsecEx.service;

import in.bm.SpringbootsecEx.entity.UserPrincipal;
import in.bm.SpringbootsecEx.entity.Users;
import in.bm.SpringbootsecEx.repo.userRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserservice implements UserDetailsService {


    @Autowired
    private userRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

         Users user = userRepo.findByUsername(username);
         if (user==null){
             System.out.println("User not found");
             throw new UsernameNotFoundException("User not found");
         }

         return new UserPrincipal(user);
         }
    }
