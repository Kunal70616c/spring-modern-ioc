package sh.surge.kunal.banking.configurations;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;


@Configuration
// Configuration Annotation used to mark the class as a configuration class
// Configuration class is a class that contains bean definitions
@ComponentScan(basePackages = "com.cognizant.banking")
// Component Scan Annotation used to scan for components
// basePackages = "com.cognizant.banking" to scan for components in the com.cognizant.banking package
@Import({DirectDebitConfigurer.class, ExternalDebitConfigurer.class})
public class TransactionConfigurer {

}
