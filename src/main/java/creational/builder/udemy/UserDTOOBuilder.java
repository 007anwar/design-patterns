package creational.builder.udemy;

import java.time.LocalDate;

//Abstract builder
public interface UserDTOOBuilder {
	//methods to build "parts" of product at a time
	UserDTOOBuilder withFirstName(String fname) ;

	UserDTOOBuilder withLastName(String lname);

	UserDTOOBuilder withBirthday(LocalDate date);

	UserDTOOBuilder withAddress(Address address);
	//method to "assemble" final product
	UserDTOO build();
	//(optional) method to fetch already built object
	UserDTOO getUserDTO();
}

