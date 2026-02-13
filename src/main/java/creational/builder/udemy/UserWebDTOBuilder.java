package creational.builder.udemy;

import java.time.LocalDate;
import java.time.Period;

//The concrete builder for UserWebDTO
//TODO implement builder
public class UserWebDTOBuilder implements UserDTOBuilder {


    private String firstName;
    private String lastName;
    private String age;
    private String address;
    private UserWebDTO dto;
    @Override
    public UserDTOBuilder withFirstName(String fname) {
        this.firstName=fname;
        return this;
    }

    @Override
    public UserDTOBuilder withLastName(String lname) {
        this.lastName=lastName;
        return this;
    }

    @Override
    public UserDTOBuilder withBirthday(LocalDate date) {
        Period ageInYears=Period.between(date,LocalDate.now());
        this.age=Integer.toString(ageInYears.getYears());
        return this;
    }

    @Override
    public UserDTOBuilder withAddress(Address address) {
        this.address=address.getHouseNumber()+"\n Street:"+address.getStreet()+"\n city"+address.getCity();
        return this;
    }

    @Override
    public UserDTO build() {
        String fullName=firstName+" "+lastName;
        dto=new UserWebDTO(fullName,address,age);
        return dto;
    }

    @Override
    public UserDTO getUserDTO() {
        return null;
    }
}
