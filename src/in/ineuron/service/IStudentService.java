package in.ineuron.service;

import in.ineuron.dto.Student;

public interface IStudentService {
	
	String save(Student student); //For create Operation
	Student findByID(Integer sid); //For Read Operation
	String updateById(Student student); //For Updating a record
	String deleteById(Integer sid); //For Deleting a record
	

}
