package org.aman.springDataJPADemo.repository;

import org.aman.springDataJPADemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query(
            value = """
                    select * from student
                    where email = :email
                    """,
            nativeQuery = true // this signifies that the provided query is a SQL query and not a JPQL query.
    )
    Optional<Student> findByEmail(@Param("email") String email);
}
