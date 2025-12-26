package qd.it.springbootstudy.controller;


import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import qd.it.springbootstudy.entity.Result;
import qd.it.springbootstudy.entity.Student;
import qd.it.springbootstudy.service.impl.StudentServiceImpl;


@RestController
@CrossOrigin//允许跨域访问
public class StudentController {
    @Resource
    StudentServiceImpl studentService;

    //搜索
    @RequestMapping("/selectByNameAndAge")
    public Result selectByNameAndAge(@RequestBody Student student) {
        return studentService.selectByNameAndAge(student);
    }


        //新增数据
    @RequestMapping("/addStudent")
    public Result addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }


    @RequestMapping(value = "/selectByStudentName",produces = "application/json;charset=utf-8")
    public Result selectByStudentName() {
        return studentService.selectByStudentName("张三");
    }


    //编辑修改
    @RequestMapping("/updateStudent")
    public Result updateStudent(@RequestBody Student student) {
        //性别为空
        return studentService.updateStudent(student);
    }


    //获取数据列表
    @RequestMapping(value = "/selectAll",produces = "application/json;charset=utf-8")
    public Result selectAll() {
        return studentService.selectAll();
    }


//删除
    @RequestMapping(value = "/deleteStudent",produces = "application/json;charset=utf-8")
    public Result deleteStudent(Integer studentId) {
    return studentService.deleteStudent(studentId);
}

    }
