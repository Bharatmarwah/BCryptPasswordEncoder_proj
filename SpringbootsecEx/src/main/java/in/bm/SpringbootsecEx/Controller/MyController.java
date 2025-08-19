package in.bm.SpringbootsecEx.Controller;

import in.bm.SpringbootsecEx.entity.Student;
import in.bm.SpringbootsecEx.entity.Users;
import in.bm.SpringbootsecEx.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController

public class MyController {
    private UserService userService;

    @GetMapping("/")
    public String ShowSession(HttpServletRequest request) {

        return "HELLO BHARAT" + request.getSession().getId();
    }


    List<Student> studentlist = new ArrayList<>(List.of(
            new Student(1, "Bharat", 70),
            new Student(2, "abhi", 67))
    );

    @GetMapping("/csrfToken")
    public CsrfToken gettoken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }


    @GetMapping("/students")
    public List<Student> displayStd() {
        return studentlist;

    }

    @PostMapping("/students")
    public Student addstudent(@RequestBody Student student) {
        studentlist.add(student);
        return student;
    }
}


//    @PostMapping("/add")
//
//    public Users addusers(@RequestBody Users users){
//    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
//    users.setPassword(encoder.encode(users.getPassword()));
//    return userService.insert(users);
//    }
//}
