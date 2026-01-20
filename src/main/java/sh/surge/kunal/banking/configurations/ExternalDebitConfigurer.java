package sh.surge.kunal.banking.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import sh.surge.kunal.banking.models.ExternalDebitTransaction;
import sh.surge.kunal.banking.models.Transaction;

@Configuration
public class ExternalDebitConfigurer {
	
	@Bean(name = "externalDebitTransaction")
	public Transaction getExternalDebitTransaction() {
		return new ExternalDebitTransaction();
	}

}
