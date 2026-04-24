package in.ineuron.main;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import in.ineuron.controller.IStudentController;
import in.ineuron.dto.Student;
import in.ineuron.factory.StudentControllerFactory;

public class TestApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		IStudentController studentController = null;

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		while (true) {

			System.out.println("Welcome to Student Database Management System");
			System.out.println("Menu:");
			System.out.println("1. Add a new student into the database");
			System.out.println("2. Read a student details from the database");
			System.out.println("3. Update a student details in database");
			System.out.println("4. Delete a student from Database");
			System.out.println("5. Exit the Application.");
			System.out.println("Please choose your Option");
			try {
				Integer choice = Integer.parseInt(br.readLine());

				switch (choice) {
				case 1:
					studentController = StudentControllerFactory.getStudentController();
					Student student = new Student();
					System.out.println("Enter the name of the student:");
					String name = br.readLine();

					System.out.println("Enter the email of the student:");
					String email = br.readLine();

					System.out.println("Enter the city of the student:");
					String city = br.readLine();

					System.out.println("Enter the country of the student:");
					String country = br.readLine();

					student.setName(name);
					student.setEmail(email);
					student.setCity(city);
					student.setCountry(country);

					String status = studentController.save(student);
					if (status.equalsIgnoreCase("Success"))
						System.out.println("Student Record was created successfully");
					else if (status.equalsIgnoreCase("failure"))
						System.out.println("Student Record wasn't created successfully");
					else
						System.out.println("Some Problem had occurred...");
					break;
				case 2:

					System.out.println("Please enter the Student ID:");
					int sid = Integer.parseInt(br.readLine());
					studentController = StudentControllerFactory.getStudentController();
					Student studentRecord = studentController.findByID(sid);
					if (studentRecord != null)
						System.out.println(studentRecord);
					else
						System.out.println("Student Record is not found");

					break;
				case 3:
					System.out.print("Enter the id of the record to be updated:: ");
					sid = Integer.parseInt(br.readLine());
					studentController = StudentControllerFactory.getStudentController();
					studentRecord = studentController.findByID(sid);
					if (studentRecord != null) {

						Student newStudent = new Student();
						newStudent.setSid(sid);

						System.out.print("StudentName ::[Old Name is :: " + studentRecord.getName() + "]:  ");
						String newName = br.readLine();
						if (newName == null || newName.equals("")) {
							newStudent.setName(studentRecord.getName());
						} else {
							newStudent.setName(newName);
						}

						System.out.print("StudentEmail ::[Old Email is :: " + studentRecord.getEmail() + "]: ");
						String newEmail = br.readLine();
						if (newEmail == null || newEmail.equals("")) {
							newStudent.setEmail(studentRecord.getEmail());
						} else {
							newStudent.setEmail(newEmail);
						}

						System.out.print("StudentCity ::[Old City is :: " + studentRecord.getCity() + "]:  ");
						String newCity = br.readLine();
						if (newCity == null || newCity.equals("")) {
							newStudent.setCity(studentRecord.getCity());
						} else {
							newStudent.setCity(newCity);
						}

						System.out.print("StudentCountry ::[Old Country is :: " + studentRecord.getCountry() + "]:  ");
						String newCountry = br.readLine();
						if (newCountry == null || newCountry.equals("")) {
							newStudent.setCountry(studentRecord.getCountry());
						} else {
							newStudent.setCountry(newCountry);
						}

						status = studentController.updateById(newStudent);
						if (status.equalsIgnoreCase("success")) {
							System.out.println("Record updated succesfully...");
						} else if (status.equalsIgnoreCase("failure")) {
							System.out.println("Record updation failed...");
						} else {
							System.out.println("Some problem occured...");
						}

					} else
						System.out.println("Record not available for the given id ::" + sid);
					break;
				case 4:
					System.out.println("Enter the Student ID");
					sid = Integer.parseInt(br.readLine());
					studentController = StudentControllerFactory.getStudentController();
					status = studentController.deleteById(sid);
					if (status.equalsIgnoreCase("Success"))
						System.out.println("Student Record was deleted successfully");
					else if (status.equalsIgnoreCase("failure"))
						System.out.println("Student Record wasn't deleted successfully");
					else
						System.out.println("Some Problem had occurred...");
					break;
				case 5:
					System.out.println("Thanks for using the application");
					System.exit(0);
					break;

				default:
					System.out.println("Please do enter options from 1,2,3,4,5 to proceed further!!");
					break;
				}
			} catch (NumberFormatException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}

	}

}
