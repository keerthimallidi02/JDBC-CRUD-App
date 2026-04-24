package in.ineuron.controller;

import in.ineuron.dto.Student;
import in.ineuron.factory.StudentServiceFactory;
import in.ineuron.service.IStudentService;

public class StudentControllerImpl implements IStudentController {
    IStudentService studentService;
	@Override
	public String save(Student student) {
		
		studentService = StudentServiceFactory.getStudentService();
		System.out.println("Implementation class name is:" +studentService.getClass().getName());
		return studentService.save(student);
	
	}

	@Override
	public Student findByID(Integer sid) {
		studentService = StudentServiceFactory.getStudentService();
		return studentService.findByID(sid);
	}

	@Override
	public String updateById(Student student) {
		studentService = StudentServiceFactory.getStudentService();
		return studentService.updateById(student);
	}

	@Override
	public String deleteById(Integer sid) {
		studentService = StudentServiceFactory.getStudentService();
		return studentService.deleteById(sid);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
