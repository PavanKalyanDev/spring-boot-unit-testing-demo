package com.example.demo.Repository;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.example.demo.model.Student;

@DataJpaTest  // Only loads JPA components + H2 in-memory database
public class StudentRepositoryTest {
	@Autowired
	private StudentRepository studentrepository;
	
	
	@Test
    void shouldSaveAndFindAllStudents() {
        // Given / Arrange
        Student student1 = new Student("Amit Kumar", "amit@example.com", 21);
        Student student2 = new Student("Priya Sharma", "priya@example.com", 19);

        studentrepository.save(student1);
        studentrepository.save(student2);

        // When / Act
        List<Student> students = studentrepository.findAll();

        // Then / Assert
        assertEquals(2, students.size());

        assertEquals("Amit Kumar", students.get(0).getName());
        assertEquals("amit@example.com", students.get(0).getEmail());
        assertEquals(21, students.get(0).getAge());

        assertNotNull(students.get(0).getId());
        assertNotNull(students.get(1).getId());
    }

}
