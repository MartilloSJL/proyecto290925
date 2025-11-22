package proyecto290925.service;

import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public boolean login(String correo, String password) {
        // DEMO: acepta cualquier correo con password "123456"
        return password != null && password.equals("123456");
    }
}