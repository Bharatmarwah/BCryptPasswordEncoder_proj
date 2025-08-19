package in.bm.SpringbootsecEx.service;
import in.bm.SpringbootsecEx.entity.Users;
import in.bm.SpringbootsecEx.repo.userRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService implements service2 {

@Autowired
private userRepo userrepo;
    @Override
    public Users insert(Users user) {
        return userrepo.save(user);
    }
}
