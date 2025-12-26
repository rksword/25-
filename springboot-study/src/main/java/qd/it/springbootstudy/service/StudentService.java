package qd.it.springbootstudy.service;

import qd.it.springbootstudy.entity.Result;
import qd.it.springbootstudy.entity.Student;

public interface StudentService {
   //Service接口中的所有方法返回值都是Result
//新增学生信息
   Result addStudent(Student student);

   Result selectByStudentName(String name);

   Result updateStudent(Student student);

   Result deleteStudent(Integer studentId);
   Result selectAll();

   Result selectByNameAndAge(Student student);



}
