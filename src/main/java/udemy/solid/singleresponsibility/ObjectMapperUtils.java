package udemy.solid.singleresponsibility;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;

public class ObjectMapperUtils {
    public <T> T mapObject(String json, Class<T> clazz)
    {
        try {
            return new ObjectMapper().readValue(json,clazz);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
