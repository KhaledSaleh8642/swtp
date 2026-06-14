package swtp.dbpractice.model.dbaccess;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import swtp.dbpractice.model.User;
import swtp.dbpractice.model.dbaccess.util.PasswordTools;

import java.util.Collection;
import java.util.List;

@Service
@Transactional
public class DBAccess {
    private final EntityManager entityManager;

    @Autowired
    public DBAccess(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public User createUser(String username,String password,String email){
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);

        byte[] salt = PasswordTools.generateSalt();
        byte[] password_hash = PasswordTools.generatePasswordHash(password,salt);
        user.setPasswordSalt(salt);
        user.setPasswordHash(password_hash);

        entityManager.persist(user);
        entityManager.flush();
        entityManager.refresh(user);
        return user;
    }
    public User findUserById(int userId){
   return entityManager.find(User.class,userId);
    }
    public Collection<User> getAllUsers(){
        return entityManager.createNamedQuery("getAllUsers", User.class).getResultList();
    }
    public User findUserByUsername(String username){
        List<User> foundUsers = entityManager.createNamedQuery("findUserByName",User.class).
                setParameter("username",username).getResultList();
        return foundUsers.isEmpty() ? null : foundUsers.get(0);
    }
    public User findUserByNameAndPassword(String username,String password){
        User user = findUserByUsername(username);
        if(user != null && PasswordTools.checkPassword(password,user.getPasswordHash(),user.getPasswordSalt())){

            return user;
        }
        else return null;
    }
    public void deleteUser(int userId){
            User user = findUserById(userId);
        if (user != null){
            entityManager.remove(user);
        }else{  System.out.println("User was not found");}
    }
}
