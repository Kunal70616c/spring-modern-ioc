package sh.surge.kunal.banking.utils;

import java.util.logging.Logger;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import sh.surge.kunal.banking.configurations.TransactionConfigurer;
import sh.surge.kunal.banking.services.TransactionService;

public class TransactionApp {

	public static void main(String[] args) {

		// Zero XML configuration
		Logger logger = Logger.getLogger("TransactionApp");
        // ApplicationContext is an interface that provides the context for the application
        // AnnotationConfigApplicationContext is a class that implements the ApplicationContext interface
        // AnnotationConfigApplicationContext is used to load the configuration from the annotation
        // TransactionConfigurer is the configuration class
        // Context is a container that holds the beans
		ApplicationContext context = 
				new AnnotationConfigApplicationContext(TransactionConfigurer.class);

        // TransactionService is a service class that uses the transaction
        // getBean is a method that returns the bean from the context
		TransactionService transactionService = context.getBean(TransactionService.class);
		logger.info("Direct Debit Transaction: " + transactionService.processDirectDebit());
		logger.info("External Debit Transaction: " + transactionService.processExternalDebit());
		

	}

}
