package org.example.webservice_uppgifter_lektion_6.repository;

import org.example.webservice_uppgifter_lektion_6.model.User;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByUsername(String username);

}
