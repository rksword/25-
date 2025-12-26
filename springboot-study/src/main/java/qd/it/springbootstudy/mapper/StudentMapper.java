package qd.it.springbootstudy.mapper;

import qd.it.springbootstudy.entity.Student;

import java.util.List;

public interface StudentMapper {
    //增删改全部都是int类型 只有查询的返回值不固定
    int deleteByPrimaryKey(Integer studentId);

    int insert(Student record);

    int insertSelective(Student record);

    Student selectByPrimaryKey(Integer studentId);

    int updateByPrimaryKeySelective(Student record);

    int updateByPrimaryKey(Student record);

    //查询结果是多条的时候，返回值是List集合
    List<Student> selectByName(String name);

    List<Student> selectAll();

    List<Student> selectByNameAndAge(Student student);



}