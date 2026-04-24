package in.ineuron.service;

import in.ineuron.dao.IStudentDao;
import in.ineuron.dto.Student;
import in.ineuron.factory.StudentDaoFactory;

public class StudentServiceImpl implements IStudentService {
IStudentDao studentDao;
	@Override
	public String save(Student student) {
		studentDao = StudentDaoFactory.getStudentDao();
		System.out.println("Implementation Class is: "+studentDao.getClass().getName()); 
		return studentDao.save(student);
		
		
	}

	@Override
	public Student findByID(Integer sid) {
		studentDao = StudentDaoFactory.getStudentDao();
		return studentDao.findByID(sid);
	}

	@Override
	public String updateById(Student student) {
		studentDao = StudentDaoFactory.getStudentDao();
		return studentDao.updateById(student);
	}

	@Override
	public String deleteById(Integer sid) {
		studentDao = StudentDaoFactory.getStudentDao();
		return studentDao.deleteById(sid);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
