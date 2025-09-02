package org.example.webservice_uppgifter_lektion_6.repository;

import org.example.webservice_uppgifter_lektion_6.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByName(String name);

}
