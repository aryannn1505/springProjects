package in.strikes.crudSpringBootDemo.service;

import in.strikes.crudSpringBootDemo.entity.Student;
import in.strikes.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    //could have directly given to repo but complex have condition to perform and check here
    public Student createStudent(Student student) {
        System.out.println("Inside Student Service");
        Student studentRep = studentRepository.saveStudent(student);
        System.out.println("Exiting Student Service");
        return studentRep;
    }
    //1. END point listen (/app/students POST)


    //2. Business logic


    //3. Interact with DB to store


    //4. Response back to client (postman)

}
