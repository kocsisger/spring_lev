package hu.inf.unideb.levspringdatafx2.backend;

import hu.inf.unideb.levspringdatafx2.backend.model.Person;
import hu.inf.unideb.levspringdatafx2.backend.model.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;

@SpringBootApplication
public class LevSpringDataFx2Application implements CommandLineRunner {

    @Autowired
    PersonRepository personRepository;

    public static void main(String[] args) {
        SpringApplication.run(LevSpringDataFx2Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Person p = new Person();
        p.setName("John");
        p.setDateOfBirth(LocalDate.of(1980, 1, 1));

        personRepository.save(p);
    }

    public void printAll(){
        for(Person p : personRepository.findAll()){
            System.out.println(p);
        }
    }
}
