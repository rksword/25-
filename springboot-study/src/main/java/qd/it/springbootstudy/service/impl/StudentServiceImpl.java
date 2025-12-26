package qd.it.springbootstudy.service.impl;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import qd.it.springbootstudy.entity.Result;
import qd.it.springbootstudy.entity.Student;
import qd.it.springbootstudy.mapper.StudentMapper;
import qd.it.springbootstudy.service.StudentService;


@Service
public class StudentServiceImpl implements StudentService {
    @Resource //注入StudentMapper对象，调用Mapper接口中的方法
    StudentMapper studentMapper;


    @Override
    public Result addStudent(Student student) {
        int index=studentMapper.insert(student);
        if(index>0){//插入成功
            return Result.success("添加成功");
        }
        return Result.fail("添加失败");
    }

    @Override
    public Result selectByStudentName(String name) {
        return Result.success(studentMapper.selectByName(name));
    }

    @Override
    public Result updateStudent(Student student) {
      int index= studentMapper.updateByPrimaryKeySelective(student);
      if(index>0){
          return Result.success("修改成功");
      }
        return Result.fail("修改失败");
    }

    @Override
    public Result deleteStudent(Integer studentId) {
        if(studentMapper.deleteByPrimaryKey(studentId)>0){
            return Result.success("删除成功");
        }
        return Result.fail("删除失败");
    }

    @Override
    public Result selectAll() {
        return Result.success(studentMapper.selectAll());
    }

    @Override
    public Result selectByNameAndAge(Student student) {
        return Result.success(studentMapper.selectByNameAndAge(student));
    }

}
