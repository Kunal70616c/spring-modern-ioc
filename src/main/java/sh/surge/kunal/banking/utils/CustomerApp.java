package sh.surge.kunal.banking.utils;

import com.github.javafaker.Faker;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import sh.surge.kunal.banking.models.CompanyAddress;
import sh.surge.kunal.banking.models.Customer;
import sh.surge.kunal.banking.models.FullName;
import sh.surge.kunal.banking.models.HomeAddress;

import java.util.logging.Logger;


public class CustomerApp {

    public static void main(String[] args) {

        // Faker Annotation used to generate random data
        Faker faker = new Faker();

        // Logger Annotation used to log messages
        Logger logger = Logger.getLogger("CustomerApp");
        // ApplicationContext Annotation used to get the context of the application
        // ClassPathXmlApplicationContext Annotation used to load the context from the XML file
        // "banking-app.xml" is the name of the XML file
        // We are using xml configuration for this example
        // In real world applications, we will use java configuration
        ApplicationContext context = new
                ClassPathXmlApplicationContext("banking-app.xml");
        // Inversion of Control
        FullName fullName1 = context.getBean("fullName", FullName.class);
        // Dependency Injection
        fullName1.setFirstName(faker.name().firstName());
        fullName1.setMiddleName(faker.name().nameWithMiddle());
        fullName1.setLastName(faker.name().lastName());
        logger.info("Full Name 1: " + fullName1);
        HomeAddress address1 = context.getBean("homeAddress", HomeAddress.class);
        // Dependency Injection
        address1.setDoorNo(faker.address().buildingNumber().toString());
        address1.setStreetName(faker.address().streetName());
        address1.setCity(faker.address().city());
        address1.setPinCode(faker.number().numberBetween(100000, 999999));
        logger.info("Address 1: " + address1);
        CompanyAddress address2 = context.getBean("companyAddress", CompanyAddress.class);
        //Dependency Injection

        address2.setDoorNo(faker.address().buildingNumber().toString());
        address2.setStreetName(faker.address().streetName());
        address2.setCity(faker.address().city());
        address2.setPinCode(faker.number().numberBetween(100000, 999999));
        logger.info("Address 2: " + address2);

        Customer customer1 = (Customer) context.getBean("customer");
        //DI
        customer1.setAccountNo(faker.number().numberBetween(10000000, 99999999));
        customer1.setContactNo(faker.number().numberBetween(99990000, 99999999));
        customer1.setEmail(faker.internet().emailAddress());
        //customer1.setAddress(address1);
        customer1.setPassword(faker.internet().password(8, 16));
        logger.info("Customer 1: " + customer1);

    }

}
