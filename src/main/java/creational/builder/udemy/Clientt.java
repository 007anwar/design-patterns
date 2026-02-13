package creational.builder.udemy;

import java.time.LocalDate;



public class Clientt {

	public static void main(String[] args) throws IllegalAccessException {
		User user = createUser();
		// Clientt has to provide director with concrete builder
		UserDTOO dto =UserDTOO.
				getBuilder()
				.withFirstName("Anwar")
					.withBirthday(user.getBirthday()).withAddress(user.getAddress())
				.build();
		System.out.println(dto);
	}

	/**
	 * This method serves the role of director in builder pattern.
	 */
	private static UserDTOO directBuild(UserDTOOBuilder builder, User user) {
		return builder.withFirstName(user.getFirstName()).withLastName(user.getLastName())
				.withBirthday(user.getBirthday()).withAddress(user.getAddress()).build();
	}

	/**
	 * Returns a sample user.
	 */
	public static User createUser() {
		User user = new User();
		user.setBirthday(LocalDate.of(1960, 5, 6));
		user.setFirstName("Ron");
		user.setLastName("Swanson");
		Address address = new Address();
		address.setHouseNumber("100");
		address.setStreet("State Street");
		address.setCity("Pawnee");
		address.setState("Indiana");
		address.setZipcode("47998");
		user.setAddress(address);
		return user;
	}

}
