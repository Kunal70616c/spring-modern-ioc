package sh.surge.kunal.banking.models;

import java.time.LocalDate;


import sh.surge.kunal.banking.facades.Account;

import lombok.Data;
@Data
public abstract class AbstractAccount implements Account {
	protected long runningTotal;
	protected LocalDate openingDate;

}
