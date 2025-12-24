package springboot.StudentManagementRestAPI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages= {"springboot.StudentManagementRestAPI","model","controller"})

public class App {
    public static void main(String[] args) {
      //  System.out.println("Spring boot application Started");
        SpringApplication.run(App.class,args);
    }
}
