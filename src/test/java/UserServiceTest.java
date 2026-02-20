import com.zeta.dao.UserDAO;
import com.zeta.model.User;
import com.zeta.model.enums.Role;
import com.zeta.services.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class UserServiceTest {

    private UserService userService;

    @BeforeEach
    void setup() {
        userService = new UserService(new UserDAO());
    }

    @Test
    void testRegisterUser() {
        userService.registerUser("alice", "Pass@123", Role.ADMIN);
        User user = userService.getUser("alice");
        Assertions.assertNotNull(user);
        Assertions.assertEquals(Role.ADMIN, user.getRole());
    }
    @Test
    void testRegisterUserWithWrongName(){

        Assertions.assertThrows(IllegalArgumentException.class, ()->userService.registerUser("1alice", "pass@123", Role.ADMIN));

    }

    @Test
    void testRegisterUserWithWrongPassword() {



        Assertions.assertThrows(IllegalArgumentException.class, ()->userService.registerUser("alice", "pass@123", Role.ADMIN));
    }
    @Test
    void testDuplicateRegistrationThrowsError() {
        userService.registerUser("bob", "Bob@123ss", Role.FINANCE_MANAGER);
        Assertions.assertThrows(IllegalArgumentException.class, () ->
                userService.registerUser("bob", "bob456", Role.ADMIN));
    }

    @Test
    void testGetAllUsers() {
        userService.registerUser("alice", "Pass@123sbnnms", Role.ADMIN);
        userService.registerUser("bob", "Pass4@56nmnj", Role.FINANCE_MANAGER);
        List<User> users = userService.getAllUsers();
        Assertions.assertEquals(2, users.size());
    }


    @Test
    void testChangeUserRole() {
        userService.registerUser("bob", "Bob@123sss", Role.FINANCE_MANAGER);
        userService.changeUserRole("bob", Role.FINANCE_MANAGER);
        Assertions.assertEquals(Role.FINANCE_MANAGER, userService.getUser("bob").getRole());
    }
}
