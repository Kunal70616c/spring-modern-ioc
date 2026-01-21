package sh.surge.kunal.banking.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import sh.surge.kunal.banking.models.ExternalDebitTransaction;
import sh.surge.kunal.banking.models.Transaction;

@Configuration
public class ExternalDebitConfigurer {
	
	@Bean(name = "externalDebitTransaction")
    // Bean Annotation used to mark the method as a bean
    // name = "externalDebitTransaction" is used to give a name to the bean
	public Transaction getExternalDebitTransaction() {
		return new ExternalDebitTransaction();
	}

}
