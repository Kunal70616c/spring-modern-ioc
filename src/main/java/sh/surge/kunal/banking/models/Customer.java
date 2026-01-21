package sh.surge.kunal.banking.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import sh.surge.kunal.banking.facades.Account;

@Data // Data Annotation used to generate getters, setters, toString, equals, and hashCode methods
@AllArgsConstructor
@NoArgsConstructor
@Component // Component Annotation used to mark the class as a Spring Bean
public class Customer {
    protected long accountNo;

    @Autowired // Autowired Annotation used to inject dependencies
    protected FullName fullName;
    @Autowired
    @Qualifier("homeAddress") // Qualifier Annotation used to specify which bean to inject
    protected Address address;
    @Autowired // Autowired Annotation used to inject dependencies
    @Qualifier("savingsAccount") // Qualifier Annotation used to specify which bean to injects
    protected Account account;
    protected long contactNo;
    protected String email;
    protected String password;

}
