package in.ineuron.controller;

import in.ineuron.dto.Student;

public interface IStudentController {
	
	String save(Student student); //For create Operation
	Student findByID(Integer sid); //For Read Operation
	String updateById(Student student); //For Updating a record
	String deleteById(Integer sid); //For Deleting a record
	

}
