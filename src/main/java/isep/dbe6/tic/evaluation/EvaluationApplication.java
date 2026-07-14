package isep.dbe6.tic.evaluation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EvaluationApplication {

    public static void main(String[] args) {
        SpringApplication.run(EvaluationApplication.class, args);
        System.out.println("DB_URLL = " + System.getenv("DB_URLL"));
    }

}
