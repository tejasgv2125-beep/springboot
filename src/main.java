import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class main {
    public static void main(String[] args) {
        //Load the configuration
        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
        Car car=context.getBean(Car.class);
        car.drive();
    }
}