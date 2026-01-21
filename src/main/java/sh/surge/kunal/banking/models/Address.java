package sh.surge.kunal.banking.models;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
//@Scope("prototype") // prototype scope is used to create a new instance of the bean every time it is requested
// default scope is singleton
// prototype scope is used to create a new instance of the bean every time it is requested
// singleton scope is used to create a single instance of the bean and reuse it

public class Address {
	private String doorNo;
	private String streetName;
	private String city;
	private long pinCode;

}
