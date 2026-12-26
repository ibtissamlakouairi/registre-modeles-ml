package master.inpt.registremodelesml.repository;

import master.inpt.registremodelesml.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {

    boolean existsByEmail(String email);

}