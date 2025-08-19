package in.bm.SpringbootsecEx.Controller;

import in.bm.SpringbootsecEx.entity.Users;
import in.bm.SpringbootsecEx.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
public class Controller2 {

    @Autowired
    private UserService userService;

    @PostMapping("/add")
    public Users save(@RequestBody Users user){
       BCryptPasswordEncoder passwordEncoder=new BCryptPasswordEncoder(12);

        user.setPassword(passwordEncoder.encode(user.getPassword()));

       return userService.insert(user);
    }



}
