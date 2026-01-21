package sh.surge.kunal.banking.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
@Configuration
public class RestConfigurer {
	
	@Bean // Bean Annotation used to mark the method as a bean
    //RestClient Annotation used to create a rest client
    // What is rest client?
    // Rest client is a client that makes rest calls to the server
	public RestClient restClient() {
		return RestClient.create();
	}

}
