package com.example.users;

import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final List<User> users = new ArrayList<>();
    private long nextId = 1;

    @PostConstruct
    void seedSampleData() {
        save(new User(null, "Leanne Graham", "Bret", "Sincere@april.biz",
                "1-770-736-8031 x56442", "hildegard.org"));
        save(new User(null, "Ervin Howell", "Antonette", "Shanna@melissa.tv",
                "010-692-6593 x09125", "anastasia.net"));
        save(new User(null, "Clementine Bauch", "Samantha", "Nathan@yesenia.net",
                "1-463-123-4447", "ramiro.info"));
        save(new User(null, "Patricia Lebsack", "Karianne", "Julianne.OConner@kory.org",
                "493-170-9623 x156", "kale.biz"));
        save(new User(null, "Chelsey Dietrich", "Kamren", "Lucio_Hettinger@annie.ca",
                "(254)954-1289", "demarco.info"));
        save(new User(null, "Mrs. Dennis Schulist", "Leopoldo_Corkery", "Karley_Dach@jasper.info",
                "1-477-935-8478 x6430", "ola.org"));
        save(new User(null, "Kurtis Weissnat", "Elwyn.Skiles", "Telly.Hoeger@billy.biz",
                "210.067.6132", "elvis.io"));
        save(new User(null, "Nicholas Runolfsdottir V", "Maxime_Nienow", "Sherwood@rosamond.me",
                "586.493.6943 x140", "jacynthe.com"));
        save(new User(null, "Glenna Reichert", "Delphine", "Chaim_McDermott@dana.io",
                "(775)976-6794 x41206", "conrad.com"));
        save(new User(null, "Clementina DuBuque", "Moriah.Stanton", "Rey.Padberg@karina.biz",
                "024-648-3804", "ambrose.net"));
    }

    public List<User> findAll() {
        return users;
    }

    public User findById(Long id) {
        for (User u : users) {
            if (u.getId().equals(id)) {
                return u;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User " + id + " not found");
    }

    public User save(User user) {
        user.setId(nextId++);
        users.add(user);
        return user;
    }

    public User update(Long id, User updated) {
        User existing = findById(id);
        existing.setName(updated.getName());
        existing.setUsername(updated.getUsername());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setWebsite(updated.getWebsite());
        return existing;
    }

    public void delete(Long id) {
        User existing = findById(id);
        users.remove(existing);
    }
}
