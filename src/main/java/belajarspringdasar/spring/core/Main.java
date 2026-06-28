package belajarspringdasar.spring.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(Main.class,args);

        MahasiswaInformatikaController controller = context.getBean(MahasiswaInformatikaController.class, args);

        controller.dataUMM("Arsya Nanda ", "202410370110056");
    }
}
