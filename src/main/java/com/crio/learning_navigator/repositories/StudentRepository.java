package com.crio.learning_navigator.repositories;

//import java.util.Optional;
import com.crio.learning_navigator.models.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Long> {

/*
 * saving and Updating
save(StudentEntity entity): Saves a new student or updates an existing one.
saveAll(Iterable<StudentEntity> entities): Saves a collection of students.
Rading and Retrieving
findById(Long id): Finds a student by their primary key. It returns an Optional<StudentEntity>, which safely handles cases where the student might not exist.
findAll(): Retrieves a List of all students from the table.
findAllById(Iterable<Long> ids): Retrieves all students whose IDs are in the provided list.
Deleting
deleteById(Long id): Deletes the student with the given ID.
delete(StudentEntity entity): Deletes a specific student entity.
deleteAll(): Deletes all records from the student table.
hecking and Counting
existsById(Long id): Returns true if a student with the given ID exists, false otherwise.
count(): Returns the total number of students in the table.
 */


}
