package udemy.solid.singleresponsibility;

import java.io.IOException;

//Handles incoming JSON requests that work on User resource/entity
public class UserController {
	//Store used by controller
    private Store store = new Store();
    private UserValidator valiadator=new UserValidator();
    private ObjectMapperUtils objectMapper=new ObjectMapperUtils();
    
    //Create a new user
    public String createUser(String userJson) throws IOException {
        User user = objectMapper.mapObject(userJson, User.class);
        if(!valiadator.validateUser(user)) {
            return "ERROR";
        }
        store.store(user);
        return "SUCCESS";
    } 



}