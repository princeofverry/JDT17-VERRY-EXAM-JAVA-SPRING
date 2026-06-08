package com.indivaragroup.jdt17.exam;

import com.indivaragroup.jdt17.exam.challenge.additional.BlueBallProblem;
import com.indivaragroup.jdt17.exam.challenge.eight.model.Student;
import com.indivaragroup.jdt17.exam.challenge.eight.repository.StudentRepository;
import com.indivaragroup.jdt17.exam.challenge.eight.service.StudentService;
import com.indivaragroup.jdt17.exam.challenge.five.AppConfig;
import com.indivaragroup.jdt17.exam.challenge.four.UserSession;
import com.indivaragroup.jdt17.exam.challenge.nine.model.Book;
import com.indivaragroup.jdt17.exam.challenge.nine.repository.BookRepository;
import com.indivaragroup.jdt17.exam.challenge.nine.service.BookService;
import com.indivaragroup.jdt17.exam.challenge.one.service.GreetingService;
import com.indivaragroup.jdt17.exam.challenge.seven.DatabaseConnection;
import com.indivaragroup.jdt17.exam.challenge.six.service.CalculatorService;
import com.indivaragroup.jdt17.exam.challenge.three.impl.Cat;
import com.indivaragroup.jdt17.exam.challenge.three.impl.Dog;
import com.indivaragroup.jdt17.exam.challenge.three.service.AnimalService;
import com.indivaragroup.jdt17.exam.challenge.two.GreetingServiceDI;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		/* TASK 1 CALL BEAN*/
		var challengeOneContext = new AnnotationConfigApplicationContext(
				GreetingService.class
		);

		GreetingService greetingService = challengeOneContext.getBean(GreetingService.class);
		System.out.println(greetingService.sayHello());
		challengeOneContext.close();

		/* TASK 2 */
		var challengeTwoContext = new AnnotationConfigApplicationContext(
				GreetingServiceDI.class,
				com.indivaragroup.jdt17.exam.challenge.two.MessageService.class
		);
		GreetingServiceDI greetingServiceDIChallengeTwo = challengeTwoContext.getBean(GreetingServiceDI.class);
		greetingServiceDIChallengeTwo.greet();
		challengeTwoContext.close();

		/* TASK 3 ANIMAL */
		var challengeThreeContext = new AnnotationConfigApplicationContext(
				AnimalService.class, Dog.class, Cat.class
		);
		/*	error gagal startup sebab Animal di implementasi 2 class, sementara hanya butuh
			Animal animal. jadi intinya ada 2 bean yang setipe Cat sama Dog
			SOLUSI : bisa dengan Primary / Qualifier
		 */
		AnimalService animalService = challengeThreeContext.getBean(AnimalService.class);
		animalService.makeSound();

		challengeThreeContext.close();

		/* TASK 4 */
		var challengeFourContext = new AnnotationConfigApplicationContext(
			UserSession.class
		);

		UserSession userSessionOne = challengeFourContext.getBean(UserSession.class);
		UserSession userSessionTwo = challengeFourContext.getBean(UserSession.class);
		System.out.println(userSessionOne == userSessionTwo); // false

		challengeFourContext.close();
		/*
			Jawaban false, jika singleton pada @Scope atau @Scope dihapus -> maka true
			sebab jika dihapus defaultnya singleton.
		 */

		/* TASK 5 */
		var challengeFiveContext = new AnnotationConfigApplicationContext(
				AppConfig.class
		);

		AppConfig appConfig = challengeFiveContext.getBean(AppConfig.class);
		System.out.println(appConfig.applicationName());
		challengeFiveContext.close();

		/* TASK 6 */
		var challengeSixContext = new AnnotationConfigApplicationContext(
				CalculatorService.class
		);

		CalculatorService calculatorService = challengeSixContext.getBean(CalculatorService.class);
		System.out.println("10 + 5 = " + calculatorService.add(10, 5));
		System.out.println("10 - 5 = " + calculatorService.subtract(10, 5));
		System.out.println("10 * 5 = " + calculatorService.multiply(10, 5));
		System.out.println("10 / 5 = " + calculatorService.divide(10, 5));
		challengeSixContext.close();

		/* TASK 7 */
		var challengeSevenContext = new AnnotationConfigApplicationContext(
				DatabaseConnection.class
		);

		DatabaseConnection databaseConnection = challengeSevenContext.getBean(DatabaseConnection.class);
		/*
			HARUSNYA CONNECTED LALU DISCONNECTED
		 */
		databaseConnection.disconnect();

		/* TASK 8 */
		var challengeEightContext = new AnnotationConfigApplicationContext(
				StudentService.class,
				StudentRepository.class
		);

		StudentService studentService = challengeEightContext.getBean(StudentService.class);
		studentService.addStudent(new Student(1L, "Budi"));
		studentService.addStudent(new Student(2L, "Andi"));
		studentService.addStudent(new Student(3L, "Siti"));
		System.out.println("=== Student List ===");
		studentService.getAllStudents().forEach(student -> System.out.println(student.getId() + " - " + student.getName()));
		challengeEightContext.close();

		/* TASK FINAL / TASK 9 */
		var challengeNineFinalContext = new AnnotationConfigApplicationContext(
				BookService.class,
				BookRepository.class
		);

		BookService bookService = challengeNineFinalContext.getBean(BookService.class);
		bookService.addBook(new Book(1L, "MAX HAVELAR"));
		bookService.addBook(new Book(2L, "MADILOG"));
		bookService.addBook(new Book(3L, "how to clean code"));
		System.out.println("=== BOOK LIST ===");
		bookService.getAllBook().forEach(book -> System.out.println(book.getId() + " - " + book.getTitle()));
		challengeNineFinalContext.close();

		/* ADDITIONAL TASK */
		var challengeAdditional= new AnnotationConfigApplicationContext(
				BlueBallProblem.class
		);

		BlueBallProblem blueBallProblem = challengeAdditional.getBean(BlueBallProblem.class);
		blueBallProblem.solution();
		challengeAdditional.close();


		SpringApplication.run(Application.class, args);
	}

}
