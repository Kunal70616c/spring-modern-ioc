package sh.surge.kunal.banking.utils;

import java.util.logging.Logger;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class UserApp {

	public static void main(String[] args) {

		Logger logger = Logger.getLogger("UserApp");
		// ClassPathXmlApplicationContext is a class that implements the ApplicationContext interface
        // ClassPathXmlApplicationContext is used to load the configuration from the xml file
        // banking-app.xml is the configuration file
        // Context is a container that holds the beans
        // Here we are loading the configuration from the xml file and creating the context
        // Here we are using application context instead of bean factory
        ApplicationContext context =
				new ClassPathXmlApplicationContext("banking-app.xml");
		UserDataDao userDataDao = context.getBean(UserDataDao.class);
		userDataDao.getUserData().entrySet().stream()
		.map(entry->entry.getKey()+" : "+entry.getValue()).forEach(logger::info);
		

	}

}
