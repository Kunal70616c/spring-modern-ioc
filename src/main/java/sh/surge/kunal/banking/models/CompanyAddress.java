package sh.surge.kunal.banking.models;

import org.springframework.stereotype.Component;

import lombok.ToString;

@Component("companyAddress")
// Component Annotation used to mark the class as a Spring Bean
@ToString(callSuper = true)
// ToString Annotation used to generate toString method, callSuper = true to include parent class fields
public class CompanyAddress extends Address {

}
