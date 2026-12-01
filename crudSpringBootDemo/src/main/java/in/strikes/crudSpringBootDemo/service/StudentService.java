package in.strikes.crudSpringBootDemo.service;

import in.strikes.crudSpringBootDemo.entity.Student;
import in.strikes.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    //could have directly given to repo but complex have condition to perform and check here
    public Student createStudent(Student studentReq) {
        return studentRepository.save(studentReq);
    }

    public Student getStudent(Long id) {
        Optional<Student> studentResp = studentRepository.findById(id);
        return studentResp.orElse(null);
        //        if(studentResp.isPresent())return studentResp.get();
//        return null;
    }

    public List<Student> getAllStudent() {
//        List<Student> students = studentRepository.findAll();
////        if(!students.isEmpty())return students;
//        return students;
        return studentRepository.findAll();
    }

    public Student updateStudent(Long id, Student studentReq) {
        Optional<Student> existing = studentRepository.findById(id);
        if(existing.isEmpty())return null;
        Student stuSave = existing.get();

        stuSave.setName(studentReq.getName());
        stuSave.setRollNo(studentReq.getRollNo());
        stuSave.setSubject(studentReq.getSubject());
        stuSave.setEmail(studentReq.getEmail());
        stuSave.setAge(studentReq.getAge());

        return studentRepository.save(stuSave);

    }


    public Boolean deleteStudent(Long id) {
        Boolean isStudent = studentRepository.existsById(id);

        if(!isStudent) return false;

        studentRepository.deleteById(id);

        return true;
    }
    //1. END point listen (/app/students POST)


    //2. Business logic


    //3. Interact with DB to store


    //4. Response back to client (postman)

}
