package in.strikes.crudSpringBootDemo.repository;

import in.strikes.crudSpringBootDemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
//    public Student saveStudent(Student studentReq) {
//        return null;
//    }
    //no implementation or override becoz it is handled by extended jparepo at runtime
}
