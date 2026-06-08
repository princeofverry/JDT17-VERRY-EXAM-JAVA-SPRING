package com.indivaragroup.jdt17.exam;

import com.indivaragroup.jdt17.exam.challenge.four.UserSession;
import com.indivaragroup.jdt17.exam.challenge.one.GreetingService;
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

		/* TASK 4 */
		var challengeFourContext = new AnnotationConfigApplicationContext(
			UserSession.class
		);

		UserSession userSessionOne = challengeFourContext.getBean(UserSession.class);
		UserSession userSessionTwo = challengeFourContext.getBean(UserSession.class);
		System.out.println(userSessionOne == userSessionTwo);
		/*
			Jawaban false, jika singleton pada @Scope -> maka true
		 */

		/* TASK 5 */



		SpringApplication.run(Application.class, args);
	}

}
