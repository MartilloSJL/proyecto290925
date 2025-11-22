package proyecto290925.repository;

import proyecto290925.model.User;
import java.util.*;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    private final Map<String, User> users = new HashMap<>();

    public User save(User user) {
        users.put(user.getCorreo(), user);
        return user;
    }

    public Optional<User> findByCorreo(String correo) {
        return Optional.ofNullable(users.get(correo));
    }

    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }
}

