package sh.surge.kunal.banking.models;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
// EqualsAndHashCode Annotation used to generate equals and hashCode methods
// callSuper = false to exclude parent class fields
// make sure to exclude parent class fields to avoid infinite recursion
@Component
public class Corporate extends Customer{

	private CompanyType companyType;
}
