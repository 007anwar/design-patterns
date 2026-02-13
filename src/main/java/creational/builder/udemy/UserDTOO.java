package creational.builder.udemy;

import java.time.LocalDate;
import java.time.Period;


//Product class
public class UserDTOO {

	private String name;
	
	private String address;
	
	private String age;

	public String getName() {
		return name;
	}

	public String getAddress() {
		return address;
	}

	public String getAge() {
		return age;
	}
	
	private void setName(String name) {
		this.name = name;
	}

	private void setAddress(String address) {
		this.address = address;
	}

	private void setAge(String age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "name=" + name + "\nage=" + age + "\naddress=" + address ;
	}
	//Get builder instance
	public static UserDTOOBuilder getBuilder() {
		return new UserDTOOBuilder();
	}
	//Builder
	public static class UserDTOOBuilder {
		
		private String firstName;
		
		private String lastName;
		
		private String age;
		
		private String address;
		
		private UserDTOO userDTO;
		
		public UserDTOOBuilder withFirstName(String fname) {
			this.firstName = fname;
			return this;
		}
		
		public UserDTOOBuilder withLastName(String lname) {
			this.lastName = lname;
			return this;
		}
		
		public UserDTOOBuilder withBirthday(LocalDate date) {
			age = Integer.toString(Period.between(date, LocalDate.now()).getYears());
			return this;
		}
		
		public UserDTOOBuilder withAddress(Address address) {
			this.address = address.getHouseNumber() + " " +address.getStreet()
						+ "\n"+address.getCity()+", "+address.getState()+" "+address.getZipcode(); 

			return this;
		}
		
		public UserDTOO build() throws IllegalAccessException {
			this.userDTO = new UserDTOO();
			if(firstName==null&&lastName==null)
				throw new IllegalArgumentException("first name or last name is required");
			userDTO.setName((firstName == null ? "" : firstName) + (lastName == null ? "" : " " + lastName));
			userDTO.setAddress(address);
			userDTO.setAge(age);
			return this.userDTO;
		}
		
		public UserDTOO getUserDTO() {
			return this.userDTO;
		}
	}
}
