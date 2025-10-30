package ru.kudryavtseva.lr7.AppH2Thymyleaf.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.kudryavtseva.lr7.AppH2Thymyleaf.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
}
