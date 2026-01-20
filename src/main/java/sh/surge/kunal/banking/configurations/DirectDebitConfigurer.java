package sh.surge.kunal.banking.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import sh.surge.kunal.banking.models.DirectDebitTransaction;
import sh.surge.kunal.banking.models.Transaction;

@Configuration // Configuration Annotation used to mark the class as a configuration class
public class DirectDebitConfigurer {
	
	@Bean(name = "directDebitTransaction")
    // Bean Annotation used to mark the method as a bean
    // name = "directDebitTransaction" to give a name to the bean
    // Bean is different from a component, it is not a Spring Bean, it is a custom bean
	public Transaction getDirectDebitTransaction() {
		return new DirectDebitTransaction();
	}

}
